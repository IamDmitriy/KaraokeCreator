package com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models

import kotlinx.serialization.Serializable

@Serializable
data class RateItemRemote(
    val code: String,
    val value: Double,
    val nameLangMap: Map<String, String>?
)