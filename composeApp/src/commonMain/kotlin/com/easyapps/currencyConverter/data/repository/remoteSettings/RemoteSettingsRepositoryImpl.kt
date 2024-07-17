package com.easyapps.currencyConverter.data.repository.remoteSettings

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.utils.StorageDirProvider
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettingsStatus
import dev.gitlive.firebase.firestore.FirebaseFirestore
import io.github.xxfast.kstore.KStore
import io.github.xxfast.kstore.file.storeOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import okio.Path.Companion.toPath
import kotlin.coroutines.CoroutineContext

interface RemoteSettingsLDS {

    val remoteSettingsFlow: StateFlow<Resource<RemoteSettings?>>

}

class RemoteSettingsLDSImpl(
    private val storageDirProvider: StorageDirProvider
) : RemoteSettingsLDS, CoroutineScope {

    private val remoteSettingsStore: KStore<RemoteSettings> = storeOf(
        file = (storageDirProvider.storageDir + "/RemoteSettingsLDSImpl_RemoteSettings").toPath()
    )

    override val remoteSettingsFlow: StateFlow<Resource<RemoteSettings?>> = remoteSettingsStore
        .updates
        .map { it ->
            Resource.success(data = it)
        }.stateIn(
            scope = this,
            started = SharingStarted.WhileSubscribed(),
            initialValue = Resource.loading()
        )

}

class RemoteSettingsRepositoryImpl(
    private val firestore: FirebaseFirestore,
    private val lds: RemoteSettingsLDS
) : RemoteSettingsRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val remoteSettings: RemoteSettings
        get() = TODO("Not yet implemented")

    override val remoteSettingsStateFlow: StateFlow<RemoteSettings>
        get() = TODO("Not yet implemented")

    override val remoteSettingsStatusFlow: StateFlow<RemoteSettingsStatus>
        get() = TODO("Not yet implemented")

    override fun update() {
        TODO("Not yet implemented")
    }

    private fun fetchData() {
        launch {
            runCatching {
                val appSettings = firestore
                    .collection("/CurrencyConverter/Prod/AppSettings/InformationSettings")
                    .get()
                    .documents
            }
        }

    }

}