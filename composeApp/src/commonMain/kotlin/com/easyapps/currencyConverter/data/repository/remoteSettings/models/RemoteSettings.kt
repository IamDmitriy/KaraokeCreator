package com.easyapps.currencyConverter.data.repository.remoteSettings.models

import kotlinx.serialization.Serializable

@Serializable
data class RemoteSettings(
    val informationSettings: InformationSettings
)


