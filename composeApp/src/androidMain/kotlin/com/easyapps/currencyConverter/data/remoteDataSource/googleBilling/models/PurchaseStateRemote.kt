package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models

enum class PurchaseStateRemote(
    val serverValue: Int
) {
    PENDING(
        serverValue = 2
    ),
    PURCHASED(
        serverValue = 1
    ),
    UNKNOWN(
        serverValue = 0
    );

    companion object {
        fun getBy(serverValue: Int): PurchaseStateRemote? {
            return entries.find { it.serverValue == serverValue }
        }
    }
}