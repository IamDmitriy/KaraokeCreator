package com.easyapps.currencyConverter.data.repository.appOpenAdd

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.isDev
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.repository.ads.AdsConstants
import com.easyapps.currencyConverter.data.repository.ads.AdsRepository
import com.easyapps.currencyConverter.data.repository.app.AppRepository
import com.easyapps.currencyConverter.model.APP_OPEN_AD_DEBUG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class AppOpenAdRepositoryImpl(
    appRepository: AppRepository,
    adsRepository: AdsRepository
) : AppOpenAdRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    private val adLoader = AppOpenAdPlatformLoader()

    // Когда показать рекламу после горячего сплеша
    private val launchAppInterval = if (isDev()) 2 else 4

    // Необходимо ли в целом показать анимацию
    private val needShowAfterSplashByLaunchFlow = MutableStateFlow(
        value = appRepository.launchCount.let { launchCount ->
            log("needShowAfterSplashByLaunchFlow launchCount = $launchCount", APP_OPEN_AD_DEBUG_TAG)
            if (launchCount == 0) return@let false
            val remainder = launchCount % launchAppInterval
            remainder == 0
        }
    )

    private val openAppAdId: String =
        if (isDev()) AdsConstants.TEST_OPEN_APP_ID else AdsConstants.PROD_OPEN_APP_ID

    // Сколько раз нужно развернуть прилу, чтобы увидеть рекламу
    private val cameFromBackgroundInterval = if (isDev()) 2 else 4

    // Сколько раз прила выходила из фона
    private val cameFromBackgroundCountFlow = MutableStateFlow(value = 0)

    private val _showAddEvent = MutableSharedFlow<Unit>()
    override val showAddEvent: Flow<Unit> = _showAddEvent

    private var needShowAfterSplash = false

    override val needWaitAddLoadFlow: StateFlow<Boolean> = combine(
        flow = needShowAfterSplashByLaunchFlow,
        flow2 = adsRepository.isAvailableFlow,
        flow3 = adLoader.hasAdFlow
    ) { needShowAfterSplashByLaunch, isAdsAvailable, hasAd ->
        log(
            "needShowAfterSplashByLaunchFlow = $needShowAfterSplashByLaunch isAdsAvailable = $isAdsAvailable hasAd = $hasAd",
            APP_OPEN_AD_DEBUG_TAG
        )

        if (!needShowAfterSplashByLaunch) return@combine false
        isAdsAvailable ?: return@combine true

        when (hasAd.status) {
            ResourceStatus.INIT -> true
            ResourceStatus.ERROR -> false
            ResourceStatus.SUCCESS -> {
                if (hasAd.data == true) {
                    needShowAfterSplash = true
                }
                hasAd.data == null
            }

            ResourceStatus.LOADING -> true
        }
    }.stateIn(
        scope = this,
        started = SharingStarted.Eagerly,
        initialValue = true
    )

    init {
        adsRepository.isAvailableFlow.onEach {
            log(
                "adsRepository.isAvailableFlow isAvailable = $it",
                APP_OPEN_AD_DEBUG_TAG
            )
            it ?: return@onEach

            if (it) clearAndReload() else adLoader.clear()
        }.launchIn(scope = this)

        combine(
            flow = adLoader.hasAdFlow,
            flow2 = cameFromBackgroundCountFlow,
        ) { hasAd, cameFromBackgroundCount ->
            log(
                "hasAd = $hasAd cameFromBackgroundCount =$cameFromBackgroundCount",
                APP_OPEN_AD_DEBUG_TAG
            )
            if (hasAd.data != true) return@combine

            val remainder = cameFromBackgroundCount % cameFromBackgroundInterval
            log("remainder = $remainder", APP_OPEN_AD_DEBUG_TAG)
            // Первый запуск прилы тоже попадёт в выход из фона
            if (cameFromBackgroundCount > 1 && remainder == 0) {
                cameFromBackgroundCountFlow.value = 0
                _showAddEvent.emit(Unit)
                return@combine
            }
        }.launchIn(
            scope = this
        )
    }

    override fun getAd(): AppOpenAdPlatformWrapper? {
        return adLoader.getAd()
    }

    override fun onAppCameFromBackground() {
        cameFromBackgroundCountFlow.update {
            val newCount = it + 1
            log("onAppCameFromBackground newCount = $newCount", APP_OPEN_AD_DEBUG_TAG)
            newCount
        }
    }

    override fun onSplashSuccess() {
        launch {
            log("needShowAfterSplash = $needShowAfterSplash", APP_OPEN_AD_DEBUG_TAG)
            if (needShowAfterSplash) {
                _showAddEvent.emit(Unit)
            }
        }
    }

    override fun clearAndReload() {
        log("clearAndReload", APP_OPEN_AD_DEBUG_TAG)
        adLoader.clearAndLoad(adId = openAppAdId)
    }
}