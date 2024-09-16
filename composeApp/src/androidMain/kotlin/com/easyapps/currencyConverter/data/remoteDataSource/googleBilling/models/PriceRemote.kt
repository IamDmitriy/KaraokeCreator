package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models

data class PriceRemote(
    val formatted: String,
    val microUnits: Long, // 1_000_000 микроединиц = 1 валюте
    val currencyCode: String
)