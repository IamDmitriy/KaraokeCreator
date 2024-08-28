package com.easyapps.currencyConverter.data.repository.billing

import android.app.Activity
import android.app.Application
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClient.BillingResponseCode
import com.android.billingclient.api.BillingClient.ProductType
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.android.billingclient.api.queryProductDetails
import com.android.billingclient.api.queryPurchasesAsync
import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.resource.error
import com.easyapps.currencyConverter.core.common.resource.loading
import com.easyapps.currencyConverter.core.common.resource.successData
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.localDataSource.billing.BillingLDS
import com.easyapps.currencyConverter.data.repository.billing.model.BillingData
import com.easyapps.currencyConverter.data.repository.billing.model.BillingException
import com.easyapps.currencyConverter.data.repository.billing.model.SubscriptionType
import com.easyapps.currencyConverter.model.BILLING_DEBUG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class GoogleBillingRepositoryImpl(
    application: Application,
    billingLDS: BillingLDS
) : BillingRepository, CoroutineScope {

    companion object {
        const val MONTH_SUBSCRIPTION_PRODUCT_ID = "month_subscription"
        const val YEAR_SUBSCRIPTION_PRODUCT_ID = "year_subscription"
        const val ALWAYS_SUBSCRIPTION_PRODUCT_ID = "always_subscription"
    }

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val startBillingEvent: MutableSharedFlow<String> = MutableSharedFlow()

    override val billingDataResourceStateFlow: MutableStateFlow<Resource<BillingData>> =
        MutableStateFlow(
            value = Resource.init(
                data = BillingData(
                    subscriptionType = billingLDS.subscriptionType,
                    productDetailsList = emptyList(),
                    purchaseList = emptyList()
                )
            )
        )

    private val billingClient = BillingClient.newBuilder(application)
        .setListener { billingResult, purchases ->
            log(
                "setListener billingResult = $billingResult, purchases = $purchases ",
                BILLING_DEBUG_TAG
            )

            if (billingResult.responseCode == BillingResponseCode.OK && purchases != null) {
                val billingDataResource = billingDataResourceStateFlow.value
                when (billingDataResource.status) {
                    ResourceStatus.INIT -> {
                        // TODO тут наверное кто-то должен трегирнуть
                        log("init", BILLING_DEBUG_TAG)
                    }

                    ResourceStatus.ERROR -> {
                        log("error", BILLING_DEBUG_TAG)
                        // TODO обнвоить данные
                    }

                    ResourceStatus.LOADING -> {
                        log("error", BILLING_DEBUG_TAG)
                    }

                    ResourceStatus.SUCCESS -> {
                        val currentBillingData: BillingData = billingDataResource.requireData()
                        BillingData(
                            productDetailsList = currentBillingData.productDetailsList,
                            purchaseList = purchases,
                            subscriptionType = findSubscription(purchaseList = purchases)
                        )
                    }
                }
            } else {
                billingDataResourceStateFlow.value = Resource.error(
                    throwable = BillingException(
                        billingResponseCode = billingResult.responseCode,
                        message = "PurchasesUpdatedListener billingResult.responseCode != Ok"
                    )
                )
            }
        }
        .build()

    override fun setConnectionAndLoadData() {
        billingDataResourceStateFlow.update { it.loading() }

        billingClient.startConnection(
            object : BillingClientStateListener {
                override fun onBillingServiceDisconnected() {
                    val throwable = BillingException(message = "onBillingServiceDisconnected")
                    billingDataResourceStateFlow.update { it.error(throwable = throwable) }
                }

                override fun onBillingSetupFinished(billingResult: BillingResult) {
                    if (billingResult.responseCode == BillingResponseCode.OK) {
                        refreshData()
                    } else {
                        val throwable = BillingException(
                            billingResponseCode = billingResult.responseCode,
                            message = "onBillingSetupFinished responseCode != OK"
                        )
                        billingDataResourceStateFlow.update { it.error(throwable = throwable) }
                    }
                }
            }
        )
    }

    override fun launchBilling(productId: String) {
        launch {
            startBillingEvent.emit(productId)
        }
    }

    fun launchBilling(productId: String, activity: Activity) {
        val productDetails = billingDataResourceStateFlow.successData?.productDetailsList?.find {
            it.productId == productId
        }

        if (productDetails == null) {
            log("productDetails = null", BILLING_DEBUG_TAG)
            return
        }

        val productDetailsParamsList = listOf(
            BillingFlowParams.ProductDetailsParams.newBuilder()
                .setProductDetails(productDetails)
                .let { builder ->
                    if (productDetails.productType == ProductType.SUBS) {
                        val offerToken =
                            productDetails.subscriptionOfferDetails?.firstOrNull()?.offerToken
                        if (offerToken != null) {
                            builder.setOfferToken(offerToken)
                        } else {
                            builder
                        }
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

    private fun findSubscription(
        purchaseList: List<Purchase>
    ): SubscriptionType {
        for (purchase in purchaseList) {
            val orderId: String = purchase.orderId ?: continue
            when (orderId) {
                MONTH_SUBSCRIPTION_PRODUCT_ID -> SubscriptionType.MONTH
                YEAR_SUBSCRIPTION_PRODUCT_ID -> SubscriptionType.YEAR
                ALWAYS_SUBSCRIPTION_PRODUCT_ID -> SubscriptionType.ALWAYS
                else -> null
            }?.let { return it }
        }

        return SubscriptionType.NON
    }

    private suspend fun loadProductDetailsList(): List<ProductDetails> {
        log("queryProductDetailsList", BILLING_DEBUG_TAG)
        val productList = listOf(
            QueryProductDetailsParams.Product.newBuilder()
                .setProductId(MONTH_SUBSCRIPTION_PRODUCT_ID)
                .setProductType(ProductType.SUBS)
                .build(),
            QueryProductDetailsParams.Product.newBuilder()
                .setProductId(YEAR_SUBSCRIPTION_PRODUCT_ID)
                .setProductType(ProductType.SUBS)
                .build(),
            QueryProductDetailsParams.Product.newBuilder()
                .setProductId(ALWAYS_SUBSCRIPTION_PRODUCT_ID)
                .setProductType(ProductType.INAPP)
                .build()
        )

        val params = QueryProductDetailsParams.newBuilder()
        params.setProductList(productList)

        return try {
            val result = billingClient.queryProductDetails(params.build())

            if (result.billingResult.responseCode != BillingResponseCode.OK) {
                throw BillingException(billingResponseCode = result.billingResult.responseCode)
            }
            val productDetailsList = result.productDetailsList
                ?: throw BillingException(message = "result.productDetailsList == null")

            productDetailsList
        } catch (throwable: Throwable) {
            log(throwable = throwable, tag = BILLING_DEBUG_TAG)
            throw throwable
        }
    }

    private suspend fun loadPurchases(): List<Purchase> {
        val params = QueryPurchasesParams.newBuilder()
            .setProductType(ProductType.SUBS)
            .setProductType(ProductType.INAPP)

        return try {
            val result = billingClient.queryPurchasesAsync(params.build())

            if (result.billingResult.responseCode != BillingResponseCode.OK) {
                throw BillingException(billingResponseCode = result.billingResult.responseCode)
            }

            result.purchasesList
        } catch (throwable: Throwable) {
            log(throwable = throwable, tag = BILLING_DEBUG_TAG)
            throw throwable
        }
    }

    private fun refreshData() {
        launch {
            runCatching {
                billingDataResourceStateFlow.update { it.loading() }
                val productDetailsList = loadProductDetailsList()
                val purchases = loadPurchases()

                BillingData(
                    productDetailsList = productDetailsList,
                    purchaseList = purchases,//TODO вероятно это всё стоит хранить отдельно тк данные ,
                    subscriptionType = findSubscription(purchases) // TODO тут нужно
                )
            }.onSuccess { billingData ->
                billingDataResourceStateFlow.update {
                    Resource.success(data = billingData)
                }
            }.onFailure { throwable ->
                billingDataResourceStateFlow.update {
                    it.error(throwable = throwable)
                }
            }
        }
    }
}