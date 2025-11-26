package com.easyapps.currencyConverter.data.repository.ads

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

actual class InterstitialAdLoaderPlatformWrapper actual constructor() {
    actual val hasAdFlow: StateFlow<Boolean> = MutableStateFlow(value = false)

    actual fun clearAndReloadInterstitialAd(interstitialAdId: String) {
    }

    actual fun clear() {
    }

    actual fun getInterstitialAdPlatformWrapper(): InterstitialAdPlatformWrapper? {
        return null
    }
}