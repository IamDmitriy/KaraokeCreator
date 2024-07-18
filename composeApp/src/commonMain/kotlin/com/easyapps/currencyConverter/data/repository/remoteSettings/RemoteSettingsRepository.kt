package com.easyapps.currencyConverter.data.repository.remoteSettings

import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import kotlinx.coroutines.flow.StateFlow

interface RemoteSettingsRepository {

    val remoteSettings: RemoteSettings
    val remoteSettingsFlow: StateFlow<RemoteSettings>

    fun update()

}

