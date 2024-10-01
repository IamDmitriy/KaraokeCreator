package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models

data class SubscriptionRemote(
    val basePlanId: String,
    val token: String,
    val tags: List<String>,
    val offerId: String?,
    val pricingPhases: List<PricingPhaseRemote>?
)

data class PricingPhaseRemote(
    val billingCycleCount: Int,
    val billingPeriod: BillingPeriodRemote,
    val price: PriceRemote,
    val recurrentMode: RecurrentModeRemote
)