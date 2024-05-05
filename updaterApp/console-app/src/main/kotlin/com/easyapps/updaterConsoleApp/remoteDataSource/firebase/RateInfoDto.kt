package com.easyapps.updaterConsoleApp.remoteDataSource.firebase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class RateInfoDto(
    @SerialName("last_update_ms")
    val lastUpdateMs: Long,
    @SerialName("base_rate_item")
    val baseRateItem: RateItemDto,
    @SerialName("rate_items")
    val rateItems: List<RateItemDto>
)

@Serializable
class RateItemDto(
    @SerialName("code")
    val code: String,
    @SerialName("name_lang_map")
    val nameLangMap: Map<String, String>?,
    @SerialName("value")
    val value: Double
)