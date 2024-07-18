package com.easyapps.currencyConverter.data.localDataSource.remoteSettings

import com.easyapps.currencyConverter.core.data.resourceLDS.ResourceLDS
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import kotlinx.coroutines.flow.StateFlow

interface RemoteSettingsLDS {

    val remoteSettingsFlow: StateFlow<ResourceLDS<RemoteSettings>>

    suspend fun save(remoteSettings: RemoteSettings)

}