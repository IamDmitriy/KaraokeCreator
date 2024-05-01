package com.easyapps.currencyConverter.data.remoteDataSource.rates.models

import kotlinx.serialization.Serializable

@Serializable
data class RateItemRemote(
    val code: String,
    val name: String,
    val value: Double
)