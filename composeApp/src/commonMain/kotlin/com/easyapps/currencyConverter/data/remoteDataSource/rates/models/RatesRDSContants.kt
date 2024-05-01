package com.easyapps.currencyConverter.data.remoteDataSource.rates.models

const val DEFAULT_CURRENCY_CODE = "RUB"

val defaultRateItemRemote = RateItemRemote(
    code = DEFAULT_CURRENCY_CODE,
    name = "Российский рубль",
    value = 1.0
)