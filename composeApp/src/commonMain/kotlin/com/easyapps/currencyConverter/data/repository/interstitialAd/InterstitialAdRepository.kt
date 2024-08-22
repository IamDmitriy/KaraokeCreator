package com.easyapps.currencyConverter.data.repository.interstitialAd

import com.easyapps.currencyConverter.data.repository.ads.InterstitialAdPlatformWrapper
import kotlinx.coroutines.flow.Flow

interface InterstitialAdRepository {

    val interstitialAdId: String?

    val showInterstitialEvent: Flow<Unit>

    fun getInterstitialAd(): InterstitialAdPlatformWrapper?
    fun clearAndReloadInterstitialAd()
    fun onMenuItemClicked()

}