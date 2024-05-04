package com.easyapps.currencyConverter.data.remoteDataSource.ratesStorageImpl

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class RateInfoResponse(
    @SerialName("last_update_ms")
    val lastUpdateMs: Long,
    @SerialName("base_rate_item")
    val baseRateItem: RateItemResponse,
    @SerialName("rate_items")
    val rateItems: List<RateItemResponse>
)

@Serializable
class RateItemResponse(
    @SerialName("code")
    val code: String,
    @SerialName("name_lang_map")
    val nameLangMap: Map<String, String>?,
    @SerialName("value")
    val value: Double
)