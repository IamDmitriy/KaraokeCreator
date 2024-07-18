package com.easyapps.currencyConverter.data.repository.remoteSettings

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.data.remoteDataSource.remoteSettings.RemoteSettingsRDS
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.remoteSettingsDefault
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlin.coroutines.CoroutineContext


class RemoteSettingsRepositoryImpl(
    private val rds: RemoteSettingsRDS
) : RemoteSettingsRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val remoteSettingsResourceFlow: StateFlow<Resource<RemoteSettings>?> =
        rds.remoteSettingsResourceFlow

    override val remoteSettingsFlow: StateFlow<RemoteSettings> = remoteSettingsResourceFlow.map {
        it?.data ?: remoteSettingsDefault
    }.stateIn(
        scope = this,
        started = SharingStarted.WhileSubscribed(),
        initialValue = remoteSettingsDefault
    )

    override val remoteSettings: RemoteSettings
        get() = remoteSettingsFlow.value

    override fun update() = rds.update()

}