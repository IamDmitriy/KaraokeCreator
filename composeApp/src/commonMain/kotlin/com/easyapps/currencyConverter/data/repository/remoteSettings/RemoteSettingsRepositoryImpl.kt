package com.easyapps.currencyConverter.data.repository.remoteSettings

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.isDev
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.loading
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.remoteSettingsDefault
import com.easyapps.currencyConverter.model.REMOTE_SETTINGS_DEBUG_TAG
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.Source
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.coroutines.CoroutineContext


class RemoteSettingsRepositoryImpl(
    private val firestore: FirebaseFirestore
) : RemoteSettingsRepository, CoroutineScope {

    private val collectionPath = if (isDev()) {
        "/CurrencyConverter/Dev/AppSettings"
    } else {
        "/CurrencyConverter/Prod/AppSettings"
    }

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val remoteSettingsResourceFlow: MutableStateFlow<Resource<RemoteSettings>> =
        MutableStateFlow(value = Resource.init())

    override val remoteSettingsFlow: StateFlow<RemoteSettings> = remoteSettingsResourceFlow.map {
        it.data ?: remoteSettingsDefault
    }.stateIn(
        scope = this,
        started = SharingStarted.WhileSubscribed(),
        initialValue = remoteSettingsDefault
    )

    override val remoteSettings: RemoteSettings
        get() = remoteSettingsFlow.value

    override fun update() {
        log("Вызвали update", REMOTE_SETTINGS_DEBUG_TAG)
        launch {
            runCatching {
                // Кладём загрузку, забирая прошлые данные
                remoteSettingsResourceFlow.update { resource -> resource.loading() }

                // Достаём данные из кэша для скорости
                val appSettingsDocumentsFromCache = firestore
                    .collection(collectionPath)
                    .get(source = Source.CACHE)
                    .documents

                log(
                    "appSettingsDocumentsFromCache = $appSettingsDocumentsFromCache",
                    REMOTE_SETTINGS_DEBUG_TAG
                )

                if (appSettingsDocumentsFromCache.isNotEmpty()) {
                    remoteSettingsResourceFlow.value = Resource.success(
                        data = appSettingsDocumentsFromCache.toRemoteSettings(
                            default = remoteSettingsDefault
                        )
                    )
                }

                delay(1000)

                // Обновляем данные от сервака
                val appSettingsDocumentsFromServer = withTimeoutOrNull(2000) {
                    try {
                        firestore
                            .collection(collectionPath)
                            .get(source = Source.SERVER)
                            .documents
                    } catch (throwable: Throwable) {
                        log(message = throwable, REMOTE_SETTINGS_DEBUG_TAG)
                        null
                    }
                }

                log(
                    "appSettingsDocumentsFromServer = $appSettingsDocumentsFromCache",
                    REMOTE_SETTINGS_DEBUG_TAG
                )

                if (appSettingsDocumentsFromServer.isNullOrEmpty()) {
                    remoteSettingsResourceFlow.update {
                        Resource.error(
                            data = it.data ?: remoteSettingsDefault,
                            throwable = Exception("Documents is empty. Default data")
                        )
                    }
                } else {
                    remoteSettingsResourceFlow.value = Resource.success(
                        data = appSettingsDocumentsFromCache.toRemoteSettings(
                            default = remoteSettingsDefault
                        )
                    )
                }
            }.onFailure {
                log(message = it, REMOTE_SETTINGS_DEBUG_TAG)
            }
        }

    }


}