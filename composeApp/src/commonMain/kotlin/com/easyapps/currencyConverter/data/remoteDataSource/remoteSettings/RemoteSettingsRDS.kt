package com.easyapps.currencyConverter.data.remoteDataSource.remoteSettings

import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import kotlinx.coroutines.flow.StateFlow

interface RemoteSettingsRDS {

    val remoteSettingsResourceFlow: StateFlow<Resource<RemoteSettings>?>

    fun update()
}