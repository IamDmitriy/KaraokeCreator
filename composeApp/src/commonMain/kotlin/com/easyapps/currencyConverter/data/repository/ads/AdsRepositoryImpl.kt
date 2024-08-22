package com.easyapps.currencyConverter.data.repository.ads

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.isAnyTestVersion
import com.easyapps.currencyConverter.core.common.isDev
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.localDataSource.ads.AdsLDS
import com.easyapps.currencyConverter.data.repository.app.AppRepository
import com.easyapps.currencyConverter.data.repository.premium.PremiumRepository
import com.easyapps.currencyConverter.data.repository.remoteSettings.RemoteSettingsRepository
import com.easyapps.currencyConverter.model.ADS_DEBUG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class AdsRepositoryImpl(
    private val appRepository: AppRepository,
    private val adsLDS: AdsLDS,
    private val remoteSettingsRepository: RemoteSettingsRepository,
    private val premiumRepository: PremiumRepository
) : AdsRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = Job() + getDispatcherAsIO()

    override val mainBannerId: String?
        get() {
            if (isAvailableFlow.value != true) return null
            return if (isDev()) AdsConstants.TEST_BANNER_ID else AdsConstants.PROD_BANNER_ID
        }

    // Пустим 5 раз без рекламы на проде
    private val offsetWithoutAdsFlow = if (isDev()) 0 else 5
    private val isAvailableByLaunchAppOffsetFlow =
        MutableStateFlow(value = appRepository.launchCount > offsetWithoutAdsFlow)


    private val sdkInitializedFlow: MutableStateFlow<Boolean?> = MutableStateFlow(value = null)

    // Нужно ли в целом включать рекламу?
    private val isEnabledFlow: Flow<Boolean?> = combine(
        flow = premiumRepository.isPremiumStateFlow,
        flow2 = remoteSettingsRepository.remoteSettingsResourceFlow.map {
            it?.data?.adsSettings?.isEnabled
        },
        flow3 = isAvailableByLaunchAppOffsetFlow
    ) { isPremium, isAdsRemoteEnabled, isAvailableByLaunchAppOffset ->
        log(
            "isPremium = $isPremium, adsSettings.isEnabled = $isAdsRemoteEnabled, isAvailableByLaunchAppOffset = $isAvailableByLaunchAppOffset",
            ADS_DEBUG_TAG
        )
        isAdsRemoteEnabled ?: return@combine null
        val isEnabled = !isPremium && isAdsRemoteEnabled && isAvailableByLaunchAppOffset

        log("isEnabled = $isEnabled", ADS_DEBUG_TAG)

        isEnabled
    }

    // Доступна ли реклама для отображания:
    // sdk инициализировано и реклама включена
    override val isAvailableFlow = combine(
        flow = isEnabledFlow,
        flow2 = sdkInitializedFlow
    ) { isEnabled, sdkInitialized ->
        log(
            "isAvailableFlow isEnabled = $isEnabled sdkInitialized = $sdkInitialized",
            ADS_DEBUG_TAG
        )
        isEnabled ?: return@combine null
        sdkInitialized ?: return@combine null

        val isAvailable = isEnabled && sdkInitialized
        log(
            "isAvailableFlow isAvailable = $isAvailable",
            ADS_DEBUG_TAG
        )
        isAvailable
    }.stateIn(
        scope = this,
        started = SharingStarted.Eagerly,
        initialValue = null
    )

    init {
        isEnabledFlow.onEach { enabled ->
            log("isEnabledFlow = $enabled", ADS_DEBUG_TAG)
            enabled ?: return@onEach

            if (enabled) initSDK() else sdkInitializedFlow.value = false
        }.launchIn(this)
    }

    override fun touch() = Unit

    private fun initSDK() {
        if (sdkInitializedFlow.value == true) return
        log("initSDK", ADS_DEBUG_TAG)
        MainScope().launch {
            platformInitYandexAdsSdk(
                onCompeted = {
                    sdkInitializedFlow.value = true
                    log("sdk was Initialized", ADS_DEBUG_TAG)
                },
                debugIndicatorEnabled = isAnyTestVersion
            )
        }
    }

}

expect fun platformInitYandexAdsSdk(
    onCompeted: () -> Unit,
    debugIndicatorEnabled: Boolean
)