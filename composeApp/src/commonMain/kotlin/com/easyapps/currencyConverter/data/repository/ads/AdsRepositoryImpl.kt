package com.easyapps.currencyConverter.data.repository.ads

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.isAnyTestVersion
import com.easyapps.currencyConverter.core.common.isDev
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.localDataSource.ads.AdsLDS
import com.easyapps.currencyConverter.data.repository.premium.PremiumRepository
import com.easyapps.currencyConverter.data.repository.remoteSettings.RemoteSettingsRepository
import com.easyapps.currencyConverter.model.ADS_DEBUG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class AdsRepositoryImpl(
    private val adsLDS: AdsLDS,
    private val remoteSettingsRepository: RemoteSettingsRepository,
    private val premiumRepository: PremiumRepository
) : AdsRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = Job() + getDispatcherAsIO()

    private val maxClickMenuItemCount: Int = if (isDev()) 1 else 3
    private val interstitialAdLoaderPlatformWrapper = InterstitialAdLoaderPlatformWrapper()

    override val mainBannerId: String?
        get() {
            if (!isAvailableFlow.value) return null
            return if (isDev()) AdsConstants.TEST_BANNER_ID else AdsConstants.PROD_BANNER_ID
        }

    override val interstitialId: String?
        get() {
            if (!isAvailableFlow.value) return null
            return if (isDev()) AdsConstants.TEST_INTERSTITIAL_ID else AdsConstants.PROD_INTERSTITIAL_ID
        }

    private val sdkInitializedFlow = MutableStateFlow(value = false)
    private val onClickItemCountsFlow: MutableStateFlow<Int> = MutableStateFlow(value = 0)
    override val showInterstitialEvent: MutableSharedFlow<Unit> = MutableSharedFlow()

    // Нужно ли в целом включать рекламу?
    private val isEnabledFlow: Flow<Boolean> = combine(
        flow = premiumRepository.isPremiumStateFlow,
        flow2 = remoteSettingsRepository.remoteSettingsFlow.map { it.adsSettings }
    ) { isPremium, adsSettings ->
        val isEnabled = !isPremium && adsSettings.isEnabled
        //adsLDS.isEnabled = isEnabled
        log(
            "isEnabled = $isEnabled isPremium = $isPremium, adsSettings.isEnabled = ${adsSettings.isEnabled}",
            ADS_DEBUG_TAG
        )
        isEnabled
    }

    // Доступна ли реклама для отображания:
    // sdk инициализировано и реклама включена
    override val isAvailableFlow = combine(
        flow = isEnabledFlow,
        flow2 = sdkInitializedFlow
    ) { isEnabled, sdkInitialized ->
        val isAvailable = isEnabled && sdkInitialized
        log(
            "isAvailableFlow isAvailable = $isAvailable isEnabled = $isEnabled sdkInitialized = $sdkInitialized",
            ADS_DEBUG_TAG
        )
        isAvailable
    }.stateIn(
        scope = this,
        started = SharingStarted.Eagerly,
        initialValue = adsLDS.isEnabled
    )

    init {
        isEnabledFlow.onEach { enabled ->
            log("isEnabledFlow = $enabled", ADS_DEBUG_TAG)
            if (enabled) initSDK()
        }.launchIn(this)

        isAvailableFlow.onEach { isAvailable ->
            if (isAvailable) {
                clearAndReloadInterstitialAd()
            }
        }.launchIn(this)

        combine(
            flow = interstitialAdLoaderPlatformWrapper.hasAdFlow,
            flow2 = onClickItemCountsFlow
        ) { hasAd, onClickMenuItemCount ->
            log("hasAd = $hasAd onClickMenuItemCount = $onClickMenuItemCount", ADS_DEBUG_TAG)
            if (onClickMenuItemCount > maxClickMenuItemCount && hasAd) {
                // сбрасываем счётчик
                onClickItemCountsFlow.value = 0
                showInterstitialEvent.emit(Unit)
            }
        }.launchIn(
            scope = this
        )
    }

    override fun touch() = Unit

    override fun onMenuItemClicked() {
        onClickItemCountsFlow.update { it + 1 }
    }

    override fun getInterstitialAd(): InterstitialAdPlatformWrapper? {
        return interstitialAdLoaderPlatformWrapper.getInterstitialAdPlatformWrapper()
    }

    override fun clearAndReloadInterstitialAd() {
        interstitialId?.let {
            interstitialAdLoaderPlatformWrapper.clearAndReloadInterstitialAd(it)
        }
    }

    private fun initSDK() {
        if (sdkInitializedFlow.value) return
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