package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models

enum class RecurrentModeRemote(
    val serverValue: Int
) {
    FINITE_RECURRING( // Списание за фиксированный период
        serverValue = 2
    ),
    INFINITE_RECURRING( // Постоянное списание по подписке
        serverValue = 1
    ),
    NON_RECURRING( // разовая оплата
        serverValue = 3
    );

    companion object {
        fun getBy(serverValue: Int): RecurrentModeRemote? {
            return entries.find { it.serverValue == serverValue }
        }
    }
}