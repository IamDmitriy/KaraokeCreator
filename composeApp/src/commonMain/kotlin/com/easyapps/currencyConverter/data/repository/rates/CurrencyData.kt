package com.easyapps.currencyConverter.data.repository.rates

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

data class CurrencyData(
    val code: String,
    val rate: Double,
    val order: Int,
    val value: Double,
    val nameTW: TextWrapper,
    val isPinned: Boolean
)