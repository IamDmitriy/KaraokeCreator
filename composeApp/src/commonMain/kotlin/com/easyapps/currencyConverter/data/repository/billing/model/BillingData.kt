package com.easyapps.currencyConverter.data.repository.billing.model

import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase

data class BillingData(
    val productDetailsList: List<ProductDetails>,
    val purchaseList: List<Purchase>,
    val subscriptionType: SubscriptionType
)