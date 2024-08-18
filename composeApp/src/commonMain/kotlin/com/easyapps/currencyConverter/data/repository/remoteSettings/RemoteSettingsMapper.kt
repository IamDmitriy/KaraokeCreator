package com.easyapps.currencyConverter.data.repository.remoteSettings

import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.AdsSettings
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.AdsSettingsRemote
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.InformationSettings
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.InformationSettingsRemote
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import com.easyapps.currencyConverter.model.REMOTE_SETTINGS_DEBUG_TAG
import dev.gitlive.firebase.firestore.DocumentSnapshot

fun List<DocumentSnapshot>.toRemoteSettings(default: RemoteSettings): RemoteSettings {
    val documentsMap = this.associateBy { it.id }

    log("documentsMap = $documentsMap", REMOTE_SETTINGS_DEBUG_TAG)

    return RemoteSettings(
        informationSettings = createInformationSettings(
            documentSnapshot = documentsMap["InformationSettings"],
            default = default.informationSettings
        ),
        adsSettings = createAdsSettings(
            documentSnapshot = documentsMap["AdsSettings"],
            default = default.adsSettings
        )
    )
}

private fun createAdsSettings(
    documentSnapshot: DocumentSnapshot?,
    default: AdsSettings
): AdsSettings {
    documentSnapshot ?: return default

    val adsSettingsRemote = documentSnapshot.data<AdsSettingsRemote>()
    log("adsSettingsRemote = $adsSettingsRemote", REMOTE_SETTINGS_DEBUG_TAG)

    return AdsSettings(
        isEnabled = adsSettingsRemote.isEnabled ?: default.isEnabled
    )
}

private fun createInformationSettings(
    documentSnapshot: DocumentSnapshot?,
    default: InformationSettings
): InformationSettings {
    documentSnapshot ?: return default

    val informationSettingsRemote = documentSnapshot.data<InformationSettingsRemote>()

    log("informationSettingsRemote = $informationSettingsRemote", REMOTE_SETTINGS_DEBUG_TAG)

    val textBlockRemote = informationSettingsRemote.textBlock
    val defaultTextBlock = default.textBlock

    val rulesBlockRemote = informationSettingsRemote.rulesBlock
    val defaultRulesBlock = default.rulesBlock
    return InformationSettings(
        textBlock = InformationSettings.TextBlock(
            isVisible = textBlockRemote?.isVisible ?: defaultTextBlock.isVisible,
            bodyLangMap = textBlockRemote?.bodyLangMap ?: defaultTextBlock.bodyLangMap,
            titleLangMap = textBlockRemote?.titleLangMap ?: defaultTextBlock.titleLangMap,
            isButtonVisible = textBlockRemote?.isButtonVisible ?: defaultTextBlock.isButtonVisible
        ),
        rulesBlock = InformationSettings.RulesBlock(
            isVisible = rulesBlockRemote?.isVisible ?: defaultRulesBlock.isVisible,
            termsOfServiceUrlLangMap = rulesBlockRemote?.termsOfServiceUrlLangMap
                ?: defaultRulesBlock.termsOfServiceUrlLangMap,
            privacyPolicyUrlLangMap = rulesBlockRemote?.privacyPolicyUrlLangMap
                ?: defaultRulesBlock.privacyPolicyUrlLangMap
        )
    )

}

