package com.easyapps.currencyConverter.data.repository.ads

import kotlinx.coroutines.flow.StateFlow

expect class InterstitialAdLoaderPlatformWrapper() {
    val hasAdFlow: StateFlow<Boolean>

    fun clearAndReloadInterstitialAd(interstitialAdId: String)

    fun clear()

    fun getInterstitialAdPlatformWrapper(): InterstitialAdPlatformWrapper?

}