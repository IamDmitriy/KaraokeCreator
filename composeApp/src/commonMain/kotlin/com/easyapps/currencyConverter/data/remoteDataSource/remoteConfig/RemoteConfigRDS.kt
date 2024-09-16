package com.easyapps.currencyConverter.data.remoteDataSource.remoteConfig

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.isDebug
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.FIREBASE_REMOTE_CONFIG_DEBUG_TAG
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.remoteconfig.FirebaseRemoteConfig
import dev.gitlive.firebase.remoteconfig.remoteConfig
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

interface RemoteConfigRDS

class RemoteConfigRDSImpl : RemoteConfigRDS, CoroutineScope {

    companion object {
        const val my_first_test_key = "my_first_test_key"
        const val my_second_test_key = "my_second_test_key"
        const val ab_test_key = "ab_test_key"
    }

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    init {
        start()
    }

    private fun start() {
        launch {
            runCatching {
                val remoteConfig: FirebaseRemoteConfig = Firebase.remoteConfig

                // Устанавливаем дефолты
                remoteConfig.setDefaults(
                    my_first_test_key to true,
                    my_second_test_key to true,
                    ab_test_key to "app_default"
                )

                remoteConfig.settings {
                    // минимальный интервал обнволения
                    if (isDebug()) {
                        minimumFetchIntervalInSeconds = 0 // раз в час
                    }
                }

                val result = remoteConfig.fetchAndActivate()
                log("fetch result =$result", FIREBASE_REMOTE_CONFIG_DEBUG_TAG)

                remoteConfig.all.forEach {
                    log(it.value.asString(), FIREBASE_REMOTE_CONFIG_DEBUG_TAG)
                }
            }.onFailure {
                log(throwable = it, tag = FIREBASE_REMOTE_CONFIG_DEBUG_TAG)
            }
        }
    }
}