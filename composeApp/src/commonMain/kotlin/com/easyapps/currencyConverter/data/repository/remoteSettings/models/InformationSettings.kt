package com.easyapps.currencyConverter.data.repository.remoteSettings.models

import kotlinx.serialization.Serializable

@Serializable
data class InformationSettings(
    val textBlock: TextBlock,
    val rulesBlock: RulesBlock
) {

    @Serializable
    data class TextBlock(
        val isVisible: Boolean,
        val bodyLangMap: Map<String, String>,
        val titleLangMap: Map<String, String>,
        val isButtonVisible: Boolean
    )

    @Serializable
    data class RulesBlock(
        val isVisible: Boolean,
        val termsOfServiceUrlLangMap: Map<String, String>,
        val privacyPolicyUrlLangMap: Map<String, String>
    )

}
