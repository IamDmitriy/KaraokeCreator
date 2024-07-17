package com.easyapps.currencyConverter.data.repository.remoteSettings

import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettingsStatus
import kotlinx.coroutines.flow.StateFlow

interface RemoteSettingsRepository {

    val remoteSettings: RemoteSettings
    val remoteSettingsStateFlow: StateFlow<RemoteSettings>
    val remoteSettingsStatusFlow: StateFlow<RemoteSettingsStatus>

    fun update()

}

