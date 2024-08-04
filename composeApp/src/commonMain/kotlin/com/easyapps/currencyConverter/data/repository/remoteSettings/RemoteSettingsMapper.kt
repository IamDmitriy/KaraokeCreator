package com.easyapps.currencyConverter.data.repository.remoteSettings

import com.easyapps.currencyConverter.data.repository.remoteSettings.models.InformationSettings
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.InformationSettingsRemote
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import dev.gitlive.firebase.firestore.DocumentSnapshot

fun List<DocumentSnapshot>.toRemoteSettings(default: RemoteSettings): RemoteSettings {
    val map = this.associateBy { it.id }

    RemoteSettings(
        informationSettings = createInformationSettings(
            documentSnapshot = map["InformationSettings"],
            default = default.informationSettings
        )
    )

    return default // TODO мапинг буду делать когда смогу дебажить
}

private fun createInformationSettings(
    documentSnapshot: DocumentSnapshot?,
    default: InformationSettings
): InformationSettings {
    documentSnapshot ?: return default

    val informationSettingsRemote = documentSnapshot.data<InformationSettingsRemote>()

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

