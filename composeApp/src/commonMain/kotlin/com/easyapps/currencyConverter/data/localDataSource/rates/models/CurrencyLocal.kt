package com.easyapps.currencyConverter.data.localDataSource.rates.models

// Класс харним локально, запоминаем сортировку
data class CurrencyLocal(
    val code: String,
    val isPinned: Boolean,
    val pinnedOrder: Int?
)