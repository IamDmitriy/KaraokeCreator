package com.easyapps.currencyConverter.data.repository.billing

import android.app.Activity
import android.app.Application
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.queryProductDetails
import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.repository.billing.model.BillingData
import com.easyapps.currencyConverter.data.repository.billing.model.PurchasesSummary
import com.easyapps.currencyConverter.data.repository.remoteSettings.RemoteSettingsRepository
import com.easyapps.currencyConverter.model.BILLING_DEBUG_TAG
import com.notmind.easynotes.repository.billingRepository.model.BillingException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class GoogleBillingRepositoryImpl2(
    application: Application,
    remoteSettingsRepository: RemoteSettingsRepository
) : CoroutineScope {

    companion object {
        const val MONTH_SUBSCRIPTION_PURCHASE_ID = "month_subscription"
        const val YEAR_SUBSCRIPTION_PURCHASE_ID = "year_subscription"
        const val ALWAYS_SUBSCRIPTION_PURCHASE_ID = "always_subscription"
    }

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    val billingDataResourceStateFlow: MutableStateFlow<Resource<BillingData>> = MutableStateFlow(
        value = Resource.init()
    )

    private var billingClient = BillingClient.newBuilder(application)
        .setListener { billingResult, purchases ->
            log(
                "setListener billingResult = $billingResult, purchases = $purchases ",
                BILLING_DEBUG_TAG
            )
            if (billingResult.responseCode == BillingClient.BillingResponseCode.OK && purchases != null) {
                val billingDataResource = billingDataResourceStateFlow.value
                when (billingDataResource.status) {
                    ResourceStatus.INIT -> {
                        // TODO тут наверное кто-то должен трегирнуть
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
                        if (billingDataResource.data == null) {
                            // TODO обнвоить данные тк ещё не подгружали
                        } else {
                            billingDataResourceStateFlow.value = Resource.success(
                                BillingData(
                                    productDetails = currentBillingData.productDetails,
                                    purchaseList = purchases,
                                    purchasesSummary = handleNewPurchaseList(purchaseList = purchases)
                                )
                            )
                        }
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


    private fun handleNewPurchaseList(
        purchaseList: List<Purchase>
    ): PurchasesSummary {
        for (purchase in purchaseList) {
            val orderId: String = purchase.orderId ?: continue
            val subscribeType = when (orderId) {
                MONTH_SUBSCRIPTION_PURCHASE_ID -> PurchasesSummary.SubscribeType.MONTH
                YEAR_SUBSCRIPTION_PURCHASE_ID -> PurchasesSummary.SubscribeType.YEAR
                ALWAYS_SUBSCRIPTION_PURCHASE_ID -> PurchasesSummary.SubscribeType.ALWAYS
                else -> null
            }

            if (subscribeType != null) {
                return PurchasesSummary(
                    subscribeType = subscribeType
                )
            }
        }

        return PurchasesSummary(
            subscribeType = PurchasesSummary.SubscribeType.NON
        )
    }
}

class GoogleBillingRepositoryImpl(
    application: Application
) : CoroutineScope {
    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    private val purchasesUpdatedListener = PurchasesUpdatedListener { billingResult, purchases ->
        // To be implemented in a later section.
        log(
            "purchasesUpdatedListener billingResult = $billingResult, purchases = $purchases",
            BILLING_DEBUG_TAG
        )

        if (billingResult.responseCode == BillingClient.BillingResponseCode.OK && purchases != null) {
            for (purchase in purchases) {
                handlePurchase(purchase)
            }
        } else if (billingResult.responseCode == BillingResponseCode.USER_CANCELED) {
            // Handle an error caused by a user cancelling the purchase flow.
        } else {
            // Handle any other error codes.
        }
    }

    private var billingClient = BillingClient.newBuilder(application)
        .setListener(purchasesUpdatedListener)
        // Configure other settings.
        .build()

    fun startConnection() {
        billingClient.startConnection(
            object : BillingClientStateListener {
                override fun onBillingServiceDisconnected() {
                    log(
                        "BillingClientStateListener onBillingServiceDisconnected",
                        BILLING_DEBUG_TAG
                    )
                    // Тут нужно сделать реконекты
                }

                override fun onBillingSetupFinished(billingResult: BillingResult) {
                    log(
                        "BillingClientStateListener onBillingSetupFinished billingResult = $billingResult",
                        BILLING_DEBUG_TAG
                    )
                    if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                        // The BillingClient is ready. You can query purchases here.
                        // Клиент готов, тут можно делать покупочки
                        log(
                            "BillingClientStateListener billingResult.responseCode ==  BillingClient.BillingResponseCode.OK",
                            BILLING_DEBUG_TAG
                        )
                    }
                }

            }
        )
    }

    fun buy(productDetailsList: List<ProductDetails>, activity: Activity) {
        MainScope().launch {
            val productDetails = productDetailsList[10]
            val offerToken = productDetails.subscriptionOfferDetails?.first()?.offerToken!!

            val productDetailsParamsList = listOf(
                BillingFlowParams.ProductDetailsParams.newBuilder()
                    .setProductDetails(productDetailsList[10])
                    //Для одноразового продукта не следует вызывать метод "установить токен предложения".
                    // Для подписки, чтобы получить токен предложения,
                    // вызовите Product Details.subscription Offer Details()
                    // для получения списка предложений, доступных пользователю.
                    .setOfferToken(offerToken)
                    .build()
            )

            val billingFlowParams = BillingFlowParams.newBuilder()
                .setProductDetailsParamsList(productDetailsParamsList)
                .build()

            val billingResult = billingClient.launchBillingFlow(activity, billingFlowParams)

            log("billingResult.responseCode = ${billingResult.responseCode}", BILLING_DEBUG_TAG)

        }
    }

    fun getPurchaseList() {
        val productList = listOf(
            QueryProductDetailsParams.Product.newBuilder()
                .setProductId("product_id_example")
                .setProductType(BillingClient.ProductType.SUBS)
                .build()
        )
        val params = QueryProductDetailsParams.newBuilder()
        params.setProductList(productList)

        launch {
            runCatching {
                log(
                    "getPurchaseList",
                    BILLING_DEBUG_TAG
                )
                billingClient.queryProductDetails(params.build())
            }.onSuccess {
                log(
                    "getPurchaseList onSuccess = $it",
                    BILLING_DEBUG_TAG
                )
                //it.productDetailsList?.let { it1 -> buy(it1) }

            }.onFailure {
                log(
                    "getPurchaseList onSuccess",
                    BILLING_DEBUG_TAG
                )
            }
        }
    }

}