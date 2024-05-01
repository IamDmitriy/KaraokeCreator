package com.easyapps.currencyConverter.data.localDataSource.rates.models

data class SavableModel(
    val code: String,
    val isPinned: Boolean,
    val pinnedOrder: Int
)