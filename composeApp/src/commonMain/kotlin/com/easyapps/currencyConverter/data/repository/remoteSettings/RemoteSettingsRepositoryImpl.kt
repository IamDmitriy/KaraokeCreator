package com.easyapps.currencyConverter.data.repository.remoteSettings

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.data.resourceLDS.ResourceLDSStatus
import com.easyapps.currencyConverter.data.localDataSource.remoteSettings.RemoteSettingsLDS
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.remoteSettingsDefault
import com.easyapps.currencyConverter.model.REMOTE_SETTINGS_DEBUG_TAG
import dev.gitlive.firebase.firestore.DocumentSnapshot
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.Source
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext


class RemoteSettingsRepositoryImpl(
    lds: RemoteSettingsLDS,
    private val firestore: FirebaseFirestore
) : RemoteSettingsRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val remoteSettingsFlow: StateFlow<RemoteSettings> = lds.remoteSettingsFlow.map {
        when (it.status) {
            ResourceLDSStatus.INIT,
            ResourceLDSStatus.EMPTY -> remoteSettingsDefault

            ResourceLDSStatus.SUCCESS -> it.requireData()
        }
    }.stateIn(
        scope = this,
        started = SharingStarted.WhileSubscribed(),
        initialValue = remoteSettingsDefault
    )

    override val remoteSettings: RemoteSettings = remoteSettingsFlow.value

    override fun update() {
        launch {
            runCatching {
                val appSettingsCollection = firestore
                    .collection("/CurrencyConverter/Prod/AppSettings")
                    .get(source = Source.SERVER) // кэш используем свой
                    .documents

                // Что будет если
                val remoteSettings = appSettingsCollection.toRemoteSettings(
                    default = remoteSettingsDefault
                )
            }.onFailure {
                log(it, REMOTE_SETTINGS_DEBUG_TAG)
            }

        }
    }

    private fun List<DocumentSnapshot>.toRemoteSettings(default: RemoteSettings): RemoteSettings {
        return default // TODO мапинг буду делать когда смогу дебажить
    }


}