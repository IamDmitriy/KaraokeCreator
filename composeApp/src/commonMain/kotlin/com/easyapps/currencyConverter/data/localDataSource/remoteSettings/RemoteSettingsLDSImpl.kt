package com.easyapps.currencyConverter.data.localDataSource.remoteSettings

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.utils.StorageDirProvider
import com.easyapps.currencyConverter.core.data.resourceLDS.ResourceLDS
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import io.github.xxfast.kstore.KStore
import io.github.xxfast.kstore.file.storeOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import okio.Path.Companion.toPath
import kotlin.coroutines.CoroutineContext

class RemoteSettingsLDSImpl(
    storageDirProvider: StorageDirProvider
) : RemoteSettingsLDS, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    private val remoteSettingsStore: KStore<RemoteSettings> = storeOf(
        file = (storageDirProvider.storageDir + "/RemoteSettingsLDSImpl_RemoteSettings").toPath()
    )

    override val remoteSettingsFlow: StateFlow<ResourceLDS<RemoteSettings>> = remoteSettingsStore
        .updates
        .map { remoteSettings ->
            if (remoteSettings != null) {
                ResourceLDS.success(
                    data = remoteSettings
                )
            } else {
                ResourceLDS.empty()
            }
        }.stateIn(
            scope = this,
            started = SharingStarted.WhileSubscribed(),
            initialValue = ResourceLDS.init()
        )

    override suspend fun save(remoteSettings: RemoteSettings) {
        remoteSettingsStore.set(value = remoteSettings)
    }

}