package com.easyapps.currencyConverter.data.repository.billing.model

data class BillingData(
    val always: Subscription,
    val monthly: Subscription,
    val yearly: Subscription
) {

    val hasPremium = always.bought || monthly.bought || yearly.bought

}