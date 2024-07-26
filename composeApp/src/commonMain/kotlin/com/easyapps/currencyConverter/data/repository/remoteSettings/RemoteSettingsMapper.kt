package com.easyapps.currencyConverter.data.repository.remoteSettings

import com.easyapps.currencyConverter.data.repository.remoteSettings.models.InformationSettings
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import dev.gitlive.firebase.firestore.DocumentSnapshot

const val INFORMATION_SETTINGS_KEY = "InformationSettings"
const val INFORMATION_SETTINGS_KEY = "text_block"
const val INFORMATION_SETTINGS_KEY = "body_lang_map"
const val INFORMATION_SETTINGS_KEY = "title_lang_map"
const val INFORMATION_SETTINGS_KEY = "title_lang_map"

fun List<DocumentSnapshot>.toRemoteSettings(default: RemoteSettings): RemoteSettings {
    val map = this.associateBy { it.id }

    RemoteSettings(
        informationSettings = createInformationSettings(
            documentSnapshot = map[INFORMATION_SETTINGS_KEY],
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

    documentSnapshot.get("")

    return default

}