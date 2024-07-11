package com.easyapps.currencyConverter.data.localDataSource.rates.models

data class StaticModel(
    val code: String,
    val symbol: String?,
    val nameLangMap: Map<String, String>?
)