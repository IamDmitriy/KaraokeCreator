package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models

data class BillingDataRemote(
    val purchases: List<PurchaseRemote>,
    val products: List<ProductRemote>,
)
