package com.easyapps.currencyConverter.data.repository.ads

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

actual class InterstitialAdLoaderPlatformWrapper {

    actual val hasAdFlow: StateFlow<Boolean> = MutableStateFlow(value = false)

    actual fun clearAndReloadInterstitialAd(interstitialAdId: String) = Unit

    actual fun getInterstitialAdPlatformWrapper(): InterstitialAdPlatformWrapper? = null
}