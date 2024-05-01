package com.easyapps.currencyConverter.data.remoteDataSource.rates.models

import kotlinx.serialization.Serializable

@Serializable
data class RateInfoRemote(
    val lastUpdateMS: Long,
    val rateItemsRemote: List<RateItemRemote>,
)