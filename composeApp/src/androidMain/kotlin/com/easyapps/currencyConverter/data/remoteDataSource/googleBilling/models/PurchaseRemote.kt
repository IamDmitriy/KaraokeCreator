package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models

data class PurchaseRemote(
    val id: String,
    val productIds: List<String>,
    val state: PurchaseStateRemote,
    val timeMS: Long,
    val token: String,
    val isAuthRenewing: Boolean,
    val quantity: Int,
    val isAcknowledged: Boolean
)

