package com.easyapps.currencyConverter.data.repository.billing.model

data class PurchasesSummary(
    val subscribeType: SubscribeType
) {
    enum class SubscribeType {
        MONTH,
        YEAR,
        ALWAYS,
        NON
    }
}

