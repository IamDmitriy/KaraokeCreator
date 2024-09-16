package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling

import com.android.billingclient.api.BillingClient.ProductType
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.ProductDetails.SubscriptionOfferDetails
import com.android.billingclient.api.Purchase
import com.easyapps.currencyConverter.core.common.models.TimeUnit
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.BillingClientState
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.BillingDataRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.BillingPeriodRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.PriceRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.PricingPhaseRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.ProductRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.PurchaseRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.PurchaseStateRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.RecurrentModeRemote
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.SubscriptionRemote
import com.easyapps.currencyConverter.data.repository.billing.model.BillingException

fun createBillingDataRemoteResource(
    productsResource: Resource<List<ProductRemote>>,
    purchaseResource: Resource<List<PurchaseRemote>>,
    billingClientState: BillingClientState
): Resource<BillingDataRemote> {
    when (billingClientState) {
        BillingClientState.CONNECTING -> return Resource.loading()
        BillingClientState.DISCONNECTED -> return Resource.error(
            throwable = BillingException(
                message = "client disconnected"
            )
        )

        is BillingClientState.ERROR -> return Resource.error(
            throwable = billingClientState.billingException
        )

        BillingClientState.CONNECTED -> Unit
    }

    val productsRemote = when (productsResource.status) {
        ResourceStatus.ERROR -> return Resource.error(
            throwable = productsResource.requireError()
        )

        ResourceStatus.LOADING -> return Resource.loading()
        ResourceStatus.INIT -> return Resource.init()
        ResourceStatus.SUCCESS -> productsResource.requireData()
    }

    val purchasesRemote = when (purchaseResource.status) {
        ResourceStatus.ERROR -> return Resource.error(
            throwable = purchaseResource.requireError()
        )

        ResourceStatus.LOADING -> return Resource.loading()
        ResourceStatus.INIT -> return Resource.init()
        ResourceStatus.SUCCESS -> purchaseResource.requireData()
    }

    return Resource.success(
        data = BillingDataRemote(
            products = productsRemote,
            purchases = purchasesRemote
        )
    )
}

fun ProductDetails.toProductRemote(): ProductRemote? {
    if (this.productType == ProductType.SUBS) {
        return ProductRemote.Subscriptions(
            id = this.productId,
            name = this.name,
            title = this.title,
            subscriptions = this.subscriptionOfferDetails?.map { it.toSubscriptionRemote() },
            sourceProductDetails = this
        )
    }

    if (productType == ProductType.INAPP) {
        return ProductRemote.InApp(
            id = this.productId,
            name = this.name,
            title = this.title,
            price = PriceRemote(
                formatted = this.oneTimePurchaseOfferDetails?.formattedPrice ?: return null,
                microUnits = this.oneTimePurchaseOfferDetails?.priceAmountMicros ?: return null,
                currencyCode = this.oneTimePurchaseOfferDetails?.priceCurrencyCode ?: return null
            ),
            sourceProductDetails = this
        )
    }

    return null
}

private fun SubscriptionOfferDetails.toSubscriptionRemote(): SubscriptionRemote {
    return SubscriptionRemote(
        basePlanId = this.basePlanId,
        token = this.offerToken,
        tags = this.offerTags,
        offerId = this.offerId,
        pricingPhases = this.pricingPhases.pricingPhaseList
            .mapNotNull { it.toPricingPhaseRemote() }
            .takeIf { it.isNotEmpty() }
    )
}

private fun ProductDetails.PricingPhase.toPricingPhaseRemote(): PricingPhaseRemote? {
    return PricingPhaseRemote(
        billingCycleCount = this.billingCycleCount,
        billingPeriod = billingPeriod.toBillingPeriod() ?: return null,
        price = PriceRemote(
            formatted = formattedPrice,
            microUnits = priceAmountMicros,
            currencyCode = priceCurrencyCode
        ),
        recurrentMode = RecurrentModeRemote.getBy(serverValue = this.recurrenceMode) ?: return null
    )
}

private fun String.toBillingPeriod(): BillingPeriodRemote? {
    var cleanString = uppercase().removePrefix("P")
    val timeUnitString = cleanString.lastOrNull()?.toString() ?: return null
    cleanString = cleanString.dropLast(1)
    val timeUnit = when (timeUnitString) {
        "D" -> TimeUnit.DAY
        "W" -> TimeUnit.WEEK
        "M" -> TimeUnit.MONTH
        "Y" -> TimeUnit.YEAR
        else -> return null
    }

    return BillingPeriodRemote(
        value = cleanString.toIntOrNull() ?: return null,
        timeUnit = timeUnit
    )
}

fun Purchase.toPurchaseRemote(): PurchaseRemote? {
    return PurchaseRemote(
        id = this.orderId ?: return null,
        productIds = this.products,
        state = PurchaseStateRemote.getBy(
            serverValue = this.purchaseState
        ) ?: return null,
        timeMS = this.purchaseTime,
        token = this.purchaseToken,
        isAuthRenewing = this.isAutoRenewing,
        isAcknowledged = isAcknowledged,
        quantity = this.quantity
    )

}