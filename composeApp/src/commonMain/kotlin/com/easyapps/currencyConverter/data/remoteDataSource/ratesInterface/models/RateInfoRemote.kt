package com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models

import kotlinx.serialization.Serializable

@Serializable
data class RateInfoRemote(
    val base: RateItemRemote,
    val lastUpdateMs: Long,
    val lastRequestMs: Long,
    val rateItemsRemote: List<RateItemRemote>
)