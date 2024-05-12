package com.easyapps.updaterModule.remoteDataSource.rateCurrencyApiImpl.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
class RateInfoResponse(
    @SerialName("meta")
    val meta: Meta,
    @SerialName("data")
    val rates: JsonElement
)

@Serializable
class Meta(
    @SerialName("last_updated_at")
    val lastUpdateDate: String
)


