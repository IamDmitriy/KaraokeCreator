package com.easyapps.currencyConverter.data.repository.ads

import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.di.AndroidKoinHelper
import com.easyapps.currencyConverter.model.ADS_DEBUG_TAG
import com.easyapps.currencyConverter.model.INTERSTITIAL_AD_DEBUG_TAG
import com.yandex.mobile.ads.common.AdRequestConfiguration
import com.yandex.mobile.ads.common.AdRequestError
import com.yandex.mobile.ads.interstitial.InterstitialAd
import com.yandex.mobile.ads.interstitial.InterstitialAdLoadListener
import com.yandex.mobile.ads.interstitial.InterstitialAdLoader
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

actual class InterstitialAdLoaderPlatformWrapper actual constructor() {

    private val _hasAdFlow = MutableStateFlow(value = false)
    actual val hasAdFlow: StateFlow<Boolean> = _hasAdFlow

    private var interstitialAd: InterstitialAd? = null

    private val adLoader = InterstitialAdLoader(AndroidKoinHelper.getApplication()).apply {
        setAdLoadListener(
            object : InterstitialAdLoadListener {
                override fun onAdFailedToLoad(error: AdRequestError) {
                    _hasAdFlow.value = false
                    log("onAdFailedToLoad error = $error", ADS_DEBUG_TAG)
                }

                override fun onAdLoaded(interstitialAd: InterstitialAd) {
                    log("onAdLoaded interstitialAd = $interstitialAd", ADS_DEBUG_TAG)
                    this@InterstitialAdLoaderPlatformWrapper.interstitialAd = interstitialAd
                    _hasAdFlow.value = true
                }
            }
        )
    }

    actual fun clearAndReloadInterstitialAd(interstitialAdId: String) {
        clear()

        val adRequestConfiguration = AdRequestConfiguration.Builder(interstitialAdId).build()
        MainScope().launch {
            runCatching {
                adLoader.loadAd(adRequestConfiguration)
            }.onFailure {
                log("adLoader.loadAd throwable = $it", INTERSTITIAL_AD_DEBUG_TAG)
            }
        }

    }

    actual fun clear() {
        interstitialAd?.setAdEventListener(null)
        interstitialAd = null
    }

    actual fun getInterstitialAdPlatformWrapper(): InterstitialAdPlatformWrapper? {
        return interstitialAd?.let {
            InterstitialAdPlatformWrapper(it)
        }
    }
}