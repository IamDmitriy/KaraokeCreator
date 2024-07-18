package com.easyapps.currencyConverter.data.remoteDataSource.remoteSettings

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.RemoteSettings
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.remoteSettingsDefault
import com.easyapps.currencyConverter.model.REMOTE_SETTINGS_DEBUG_TAG
import dev.gitlive.firebase.firestore.DocumentSnapshot
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.Source
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class RemoteSettingsRDSImpl(
    private val firestore: FirebaseFirestore
) : RemoteSettingsRDS, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val remoteSettingsResourceFlow: MutableStateFlow<Resource<RemoteSettings>?> =
        MutableStateFlow(value = null)

    override fun update() {
        launch {
            runCatching {
                remoteSettingsResourceFlow.value = Resource.loading()

                val appSettingsDocumentsFromCache = firestore
                    .collection("/CurrencyConverter/Prod/AppSettings")
                    .get(source = Source.CACHE) // кэш используем свой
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

                val appSettingsDocumentsFromServer = firestore
                    .collection("/CurrencyConverter/Prod/AppSettings")
                    .get(source = Source.SERVER) // кэш используем свой
                    .documents

                log(
                    "appSettingsDocumentsFromServer = $appSettingsDocumentsFromCache",
                    REMOTE_SETTINGS_DEBUG_TAG
                )

                if (appSettingsDocumentsFromServer.isEmpty()) {
                    remoteSettingsResourceFlow.update {

                        it.error(//TODO тут не забудь закинуть данные из кэша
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
            }
        }

    }

    private fun List<DocumentSnapshot>.toRemoteSettings(default: RemoteSettings): RemoteSettings {
        return default // TODO мапинг буду делать когда смогу дебажить
    }

}