package com.easyapps.currencyConverter.data.repository.billing.model

data class Subscription(
    val name: String,
    val bought: Boolean,
    val priceText: String,
    val productId: String,
    val offerToken: String?
)