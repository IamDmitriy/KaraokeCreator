package com.easyapps.currencyConverter.data.localDataSource.rates.models

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

// Класс харним локально, запоминаем сортировку
data class CurrencyLocal(
    val code: String,
    val nameTW: TextWrapper?,
    val isPinned: Boolean,
    val pinnedOrder: Int?
)