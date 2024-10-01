package com.easyapps.currencyConverter.data.repository

import android.app.Application
import android.content.Intent
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.loading
import com.easyapps.currencyConverter.data.repository.billing.AndroidBillingRepository
import com.easyapps.currencyConverter.data.repository.billing.BillingEvent
import com.easyapps.currencyConverter.data.repository.billing.model.BillingData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import ru.rustore.sdk.billingclient.RuStoreBillingClient
import ru.rustore.sdk.billingclient.model.product.Product
import ru.rustore.sdk.billingclient.model.purchase.PaymentResult
import ru.rustore.sdk.billingclient.model.purchase.Purchase
import ru.rustore.sdk.billingclient.usecase.ProductsUseCase
import ru.rustore.sdk.billingclient.usecase.PurchasesUseCase
import ru.rustore.sdk.billingclient.utils.pub.checkPurchasesAvailability
import ru.rustore.sdk.core.feature.model.FeatureAvailabilityResult
import ru.rustore.sdk.core.util.RuStoreUtils
import java.util.UUID

class RuStoreBillingRepositoryImpl(
    private val rds: RuStoreBillingRDS
) : AndroidBillingRepository {
    override val billingEventFlow: Flow<BillingEvent>
        get() = TODO("Not yet implemented")

    override val billingDataResourceFlow: StateFlow<Resource<BillingData>>
        get() = TODO("Not yet implemented")

    override fun refresh() {
        TODO("Not yet implemented")
    }

    override fun restore() {
        TODO("Not yet implemented")
    }

    override fun cancel() {
        TODO("Not yet implemented")
    }

    override fun buy(offerToken: String?, productId: String) {
        TODO("Not yet implemented")
    }

    override fun onNewIntent(intent: Intent) {
        rds.onNewIntent(intent)
    }

}

interface RuStoreBillingRDS {


    fun onNewIntent(intent: Intent)
}

class RuStoreBillingRDSImpl(
    private val billingClient: RuStoreBillingClient,
    private val application: Application
) : RuStoreBillingRDS {

    private val purchasesAvailabilityStateResource =
        MutableStateFlow<Resource<FeatureAvailabilityResult>>(
            value = Resource.init()
        )

    fun start() {
        checkPurchasesAvailability()
    }

    private fun checkPurchasesAvailability() {
        purchasesAvailabilityStateResource.update { it.loading() }

        RuStoreBillingClient.checkPurchasesAvailability(
            context = application
        ).addOnSuccessListener { result ->
            when (result) {
                FeatureAvailabilityResult.Available -> {
                    // Process purchases available
                }

                is FeatureAvailabilityResult.Unavailable -> {
                    val ruStoreException = result.cause
                    //ruStoreException.resolveForBilling(context = application)

                    // описание ошибок тут
                    // https://www.rustore.ru/help/sdk/payments/kotlin-java/6-1-0#handlingerrors
                    // Process purchases unavailable
                }
            }
        }.addOnFailureListener { throwable ->
            // Process unknown error
        }
    }


    fun isInstalled(): Boolean {
        return RuStoreUtils.isRuStoreInstalled(context = application)
    }

    fun handleIntent(intent: Intent) {
        billingClient.onNewIntent(intent)
    }

    fun openRuStoreAuthorization() {
        RuStoreUtils.openRuStoreAuthorization(context = application)
    }


    fun getProducts(
        productIds: List<String>
    ) {
        val productsUseCase: ProductsUseCase = billingClient.products
        productsUseCase.getProducts(
            productIds = productIds
        ).addOnSuccessListener { products: List<Product> ->
            // Process success
        }.addOnFailureListener { throwable: Throwable ->
            // Process error
        }
    }

    fun purchase(
        productId: String
    ) {
        val purchasesUseCase: PurchasesUseCase = billingClient.purchases
        purchasesUseCase.purchaseProduct(
            productId = productId,
            orderId = UUID.randomUUID().toString(),
            quantity = 1,
            developerPayload = null,
        ).addOnSuccessListener { paymentResult: PaymentResult ->
            when (paymentResult) {
                // Process PaymentResult
                is PaymentResult.Cancelled -> TODO()
                is PaymentResult.Failure -> TODO()
                PaymentResult.InvalidPaymentState -> TODO()
                is PaymentResult.Success -> TODO()
            }
        }.addOnFailureListener { throwable: Throwable ->
            // Process error
        }
    }

    fun getPurchaseInfo(
        purchaseId: String
    ) {
        val purchasesUseCase: PurchasesUseCase = billingClient.purchases
        purchasesUseCase.getPurchaseInfo(purchaseId)
            .addOnSuccessListener { purchase: Purchase ->
                // Process success
            }
            .addOnFailureListener { throwable: Throwable ->
                // Process error
            }
    }

    fun getPurchases() {
        val purchasesUseCase: PurchasesUseCase = billingClient.purchases
        purchasesUseCase.getPurchases()
            .addOnSuccessListener { purchases: List<Purchase> ->
                // Process success
            }
            .addOnFailureListener { throwable: Throwable ->
                // Process error
            }
    }
}