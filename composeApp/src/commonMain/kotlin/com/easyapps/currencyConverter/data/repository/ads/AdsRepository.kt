package com.easyapps.currencyConverter.data.repository.ads

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface AdsRepository {

    val mainBannerId: String?
    val interstitialId: String?
    val isAvailableFlow: StateFlow<Boolean>
    val showInterstitialEvent: Flow<Unit>

    fun touch()

    fun getInterstitialAd(): InterstitialAdPlatformWrapper?
    fun clearAndReloadInterstitialAd()
    fun onMenuItemClicked()

}