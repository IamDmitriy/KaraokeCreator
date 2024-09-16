package com.easyapps.currencyConverter.data.repository.remoteSettings.models

import kotlinx.serialization.Serializable

@Serializable
data class PremiumSettingsRemote(
    val descriptionItems: List<DescriptionItemResponse>? = null
) {

    @Serializable
    data class DescriptionItemResponse(
        val id: String? = null,
        val order: Int? = null,
        val conditions: ConditionsResponse? = null,
        val titleLangMap: Map<String, String>? = null,
        val descriptionLangMap: Map<String, String>? = null
    )

}