package com.easyapps.currencyConverter.data.repository.interstitialAd

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.isDev
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.repository.ads.AdsConstants
import com.easyapps.currencyConverter.data.repository.ads.AdsRepository
import com.easyapps.currencyConverter.data.repository.ads.InterstitialAdLoaderPlatformWrapper
import com.easyapps.currencyConverter.data.repository.ads.InterstitialAdPlatformWrapper
import com.easyapps.currencyConverter.model.INTERSTITIAL_AD_DEBUG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlin.coroutines.CoroutineContext

class InterstitialAdRepositoryImpl(
    private val adsRepository: AdsRepository
) : InterstitialAdRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val interstitialAdId: String?
        get() {
            if (adsRepository.isAvailableFlow.value != true) return null
            return if (isDev()) AdsConstants.TEST_INTERSTITIAL_ID else AdsConstants.PROD_INTERSTITIAL_ID
        }

    override val showInterstitialEvent: MutableSharedFlow<Unit> = MutableSharedFlow()

    private val interstitialAdLoaderPlatformWrapper = InterstitialAdLoaderPlatformWrapper()

    // Позволяем кликать
    private val maxClickMenuItemCount: Int = if (isDev()) 2 else 4
    private val onClickItemCountsFlow: MutableStateFlow<Int> = MutableStateFlow(value = 0)

    init {
        combine(
            flow = interstitialAdLoaderPlatformWrapper.hasAdFlow,
            flow2 = onClickItemCountsFlow
        ) { hasAd, onClickMenuItemCount ->
            log(
                "hasAd = $hasAd onClickMenuItemCount = $onClickMenuItemCount",
                INTERSTITIAL_AD_DEBUG_TAG
            )
            if (onClickMenuItemCount >= maxClickMenuItemCount && hasAd) {
                // сбрасываем счётчик
                onClickItemCountsFlow.value = 0
                showInterstitialEvent.emit(Unit)
            }
        }.launchIn(
            scope = this
        )

        adsRepository.isAvailableFlow.onEach { isAdsAvailable ->
            log("adsRepository.isAvailableFlow = $isAdsAvailable", INTERSTITIAL_AD_DEBUG_TAG)

            isAdsAvailable ?: return@onEach

            if (isAdsAvailable) {
                clearAndReloadInterstitialAd()
            } else {
                clear()
            }
        }.launchIn(this)
    }

    override fun getInterstitialAd(): InterstitialAdPlatformWrapper? {
        return interstitialAdLoaderPlatformWrapper.getInterstitialAdPlatformWrapper()
    }

    override fun clearAndReloadInterstitialAd() {
        interstitialAdId?.let {
            interstitialAdLoaderPlatformWrapper.clearAndReloadInterstitialAd(it)
        }
    }

    private fun clear() {
        interstitialAdLoaderPlatformWrapper.clear()
    }

    override fun onMenuItemClicked() {
        onClickItemCountsFlow.update { it + 1 }
    }
}