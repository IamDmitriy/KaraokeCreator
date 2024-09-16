package com.easyapps.currencyConverter.data.repository.remoteSettings.models

import com.easyapps.currencyConverter.core.common.conditions.conditions.Conditions
import kotlinx.serialization.Serializable

@Serializable
data class PremiumSettings(
    val descriptionItems: List<DescriptionItem>
) {

    @Serializable
    data class DescriptionItem(
        val id: String,
        val order: Int,
        val conditions: Conditions,
        val titleLangMap: Map<String, String>,
        val descriptionLangMap: Map<String, String>?
    )

}
