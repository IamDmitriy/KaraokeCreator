package com.easyapps.updaterModule.remoteDataSource.ratesCBRImpl.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
class RateInfoResponse(
    @SerialName("timestamp")
    val lastUpdateSec: Long,
    @SerialName("rates")
    val rates: JsonElement,
    @SerialName("base")
    val baseCurrencyCode: String
)


