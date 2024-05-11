package com.easyapps.currencyConverter.data.localDataSource.rates.models

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

data class StaticModel(
    val code: String,
    val nameTW: TextWrapper,
    val symbol: String?
)