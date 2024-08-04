package com.easyapps.currencyConverter.data.repository.remoteSettings.models

import kotlinx.serialization.Serializable

@Serializable
data class InformationSettingsRemote(
    val textBlock: TextBlockRemote?,
    val rulesBlock: RulesBlockRemote?
) {

    @Serializable
    data class TextBlockRemote(
        val isVisible: Boolean?,
        val bodyLangMap: Map<String, String>?,
        val titleLangMap: Map<String, String>?,
        val isButtonVisible: Boolean?
    )

    @Serializable
    data class RulesBlockRemote(
        val isVisible: Boolean?,
        val termsOfServiceUrlLangMap: Map<String, String>?,
        val privacyPolicyUrlLangMap: Map<String, String>?
    )

}