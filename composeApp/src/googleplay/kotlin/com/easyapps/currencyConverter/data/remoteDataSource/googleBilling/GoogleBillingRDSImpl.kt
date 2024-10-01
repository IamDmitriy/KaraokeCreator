package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling

import android.app.Activity
import android.app.Application
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClient.BillingResponseCode
import com.android.billingclient.api.BillingClient.ProductType
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.PendingPurchasesParams
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.android.billingclient.api.queryProductDetails
import com.android.billingclient.api.queryPurchasesAsync
import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.error
import com.easyapps.currencyConverter.core.common.resource.loading
import com.easyapps.currencyConverter.core.common.resource.successData
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.BillingClientState
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.BillingDataRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.ProductRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.ProductRequest
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.ProductTypeRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.PurchaseRemote
import com.easyapps.currencyConverter.data.repository.billing.BillingEvent
import com.easyapps.currencyConverter.data.repository.billing.GoogleBillingEvent
import com.easyapps.currencyConverter.data.repository.billing.model.BillingException
import com.easyapps.currencyConverter.model.BILLING_DEBUG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class GoogleBillingRDSImpl(
    application: Application
) : GoogleBillingRDS, CoroutineScope {

    companion object {
        const val SUBSCRIPTION_PRODUCT_ID = "subscription"
    }

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    private val billingClientStateFlow = MutableStateFlow<BillingClientState>(
        value = BillingClientState.DISCONNECTED
    )

    private val productsResourceFlow =
        MutableStateFlow<Resource<List<ProductRemote>>>(value = Resource.init())
    private val purchaseResourceFlow =
        MutableStateFlow<Resource<List<PurchaseRemote>>>(value = Resource.init())

    override val billingEventFlow: MutableSharedFlow<BillingEvent> = MutableSharedFlow()

    override val billingDataRemoteResourceStateFlow: StateFlow<Resource<BillingDataRemote>> =
        combine(
            flow = productsResourceFlow,
            flow2 = purchaseResourceFlow,
            flow3 = billingClientStateFlow
        ) { productsResource, purchaseResource, billingClientState ->
            log(
                message = "productsResource = $productsResource, purchaseResource = $purchaseResource, billingClientState = $billingClientState",
                tag = BILLING_DEBUG_TAG
            )

            createBillingDataRemoteResource(
                productsResource = productsResource,
                purchaseResource = purchaseResource,
                billingClientState = billingClientState
            )
        }.stateIn(
            scope = this,
            started = SharingStarted.Eagerly,
            initialValue = Resource.init()
        )

    private val billingClient = BillingClient.newBuilder(application)
        .setListener { billingResult, purchases ->
            // TODO тут не понятно, приходят ли покупки сразу при подключении
            // Если приходят - можно убрать первоначальную загрузку
            log(
                "setListener billingResult = $billingResult, purchases = $purchases ",
                BILLING_DEBUG_TAG
            )

            if (billingResult.responseCode == BillingResponseCode.OK) {
                purchaseResourceFlow.value = Resource.success(
                    data = purchases?.mapNotNull { it.toPurchaseRemote() } ?: emptyList()
                )
            } else {
                purchaseResourceFlow.update {
                    it.error(
                        throwable = BillingException(
                            billingResponseCode = billingResult.responseCode,
                            message = "PurchasesUpdatedListener billingResult.responseCode != Ok"
                        )
                    )
                }
            }
        }
        .enablePendingPurchases(
            PendingPurchasesParams
                .newBuilder()
                .enableOneTimeProducts().build()
        )
        .build()

    init {
        log(message = "GoogleBillingRDSImpl init", tag = BILLING_DEBUG_TAG)
        billingClientStateFlow.onEach {
            when (it) {
                BillingClientState.CONNECTED -> loadData()
                BillingClientState.CONNECTING,
                BillingClientState.DISCONNECTED,
                is BillingClientState.ERROR -> Unit
            }
        }.launchIn(
            scope = this
        )
    }

    override fun start() {
        log(message = "GoogleBillingRDSImpl start", tag = BILLING_DEBUG_TAG)
        connect()
    }

    override fun buy(
        productId: String,
        offerToken: String?
    ) {
        log(message = "productId = $productId, offerToken = $offerToken", tag = BILLING_DEBUG_TAG)

        val productRemote = billingDataRemoteResourceStateFlow.successData?.products?.find {
            it.id == productId
        }

        if (productRemote == null) {
            log(message = "productRemote = null", tag = BILLING_DEBUG_TAG)
            return
        }

        GoogleBillingEvent(
            productRemote = productRemote,
            offerToken = offerToken
        )
    }

    override fun launchBilling(
        activity: Activity,
        productDetails: ProductDetails,
        offerToken: String?
    ) {
        val productDetailsParamsList = listOf(
            BillingFlowParams.ProductDetailsParams.newBuilder()
                .setProductDetails(productDetails)
                .let { builder ->
                    if (productDetails.productType == ProductType.SUBS && offerToken != null) {
                        builder.setOfferToken(offerToken)
                    } else {
                        builder
                    }
                }.build()
        )

        val billingFlowParams = BillingFlowParams.newBuilder()
            .setProductDetailsParamsList(productDetailsParamsList)
            .build()

        val billingResult = billingClient.launchBillingFlow(activity, billingFlowParams)

        log("billingResult.responseCode = ${billingResult.responseCode}", BILLING_DEBUG_TAG)
    }

    private fun connect() {
        billingClient.startConnection(
            object : BillingClientStateListener {
                override fun onBillingServiceDisconnected() {
                    billingClientStateFlow.value = BillingClientState.DISCONNECTED
                }

                override fun onBillingSetupFinished(billingResult: BillingResult) {
                    if (billingResult.responseCode == BillingResponseCode.OK) {
                        billingClientStateFlow.value = BillingClientState.CONNECTED
                    } else {
                        val throwable = BillingException(
                            billingResponseCode = billingResult.responseCode,
                            message = "onBillingSetupFinished responseCode != OK"
                        )
                        billingClientStateFlow.value =
                            BillingClientState.ERROR(billingException = throwable)
                    }
                }
            }
        )
    }

    private fun loadData() {
        launch {
            runCatching {
                loadProductDetailsList(
                    productRequestList = listOf(
                        ProductRequest(
                            productId = SUBSCRIPTION_PRODUCT_ID,
                            productTypeRemote = ProductTypeRemote.SUBSCRIPTION
                        )
                    )
                )

                loadPurchases()
            }
        }
    }

    private suspend fun loadPurchases() {
        purchaseResourceFlow.update { it.loading() }

        val params = QueryPurchasesParams.newBuilder()
            .setProductType(ProductType.SUBS)
            .setProductType(ProductType.INAPP)

        val result = billingClient.queryPurchasesAsync(params.build())

        if (result.billingResult.responseCode != BillingResponseCode.OK) {
            purchaseResourceFlow.update {
                it.error(
                    throwable = BillingException(
                        billingResponseCode = result.billingResult.responseCode
                    )
                )
            }
        }

        purchaseResourceFlow.update {
            Resource.success(
                data = result.purchasesList.mapNotNull {
                    it.toPurchaseRemote()
                }
            )
        }
    }

    private suspend fun loadProductDetailsList(
        productRequestList: List<ProductRequest>
    ) {
        productsResourceFlow.update { it.loading() }

        log("queryProductDetailsList", BILLING_DEBUG_TAG)

        val list = productRequestList.map {
            QueryProductDetailsParams.Product.newBuilder()
                .setProductId(it.productId)
                .setProductType(
                    when (it.productTypeRemote) {
                        ProductTypeRemote.IN_APP -> ProductType.SUBS
                        ProductTypeRemote.SUBSCRIPTION -> ProductType.SUBS
                    }
                )
                .build()
        }

        val params = QueryProductDetailsParams.newBuilder()
        params.setProductList(list)

        val result = billingClient.queryProductDetails(params.build())

        if (result.billingResult.responseCode != BillingResponseCode.OK) {
            productsResourceFlow.update {
                it.error(
                    throwable = BillingException(
                        billingResponseCode = result.billingResult.responseCode
                    )
                )
            }
        }

        val productDetailsList = result.productDetailsList?.toList()
        if (productDetailsList == null) {
            productsResourceFlow.update {
                it.error(
                    throwable = BillingException(message = "result.productDetailsList == null")
                )
            }
        }

        productsResourceFlow.update {
            Resource.success(
                data = productDetailsList
                    ?.mapNotNull { it.toProductRemote() }
                    ?: emptyList()
            )
        }
    }

}