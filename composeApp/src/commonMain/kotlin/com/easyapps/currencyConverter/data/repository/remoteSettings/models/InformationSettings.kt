package com.easyapps.currencyConverter.data.repository.remoteSettings.models

data class InformationSettings(
    val textBlock: TextBlock,
    val rulesBlock: RulesBlock
) {

    data class TextBlock(
        val isVisible: Boolean,
        val bodyLangMap: Map<String, String>,
        val titleLangMap: Map<String, String>,
        val isButtonVisible: Boolean
    )

    data class RulesBlock(
        val isVisible: Boolean,
        val termsOfServiceUrlLangMap: Map<String, String>,
        val privacyPolicyUrlLangMap: Map<String, String>
    )

}
