package com.easyapps.currencyConverter.data.remoteDataSource.rates.models

data class RateInfoRemote(
    val lastUpdateMS: Long,
    val rateItemsRemote: List<RateItemRemote>,
)