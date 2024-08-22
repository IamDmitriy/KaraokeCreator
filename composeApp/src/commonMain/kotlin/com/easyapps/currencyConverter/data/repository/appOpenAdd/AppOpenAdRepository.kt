package com.easyapps.currencyConverter.data.repository.appOpenAdd

import kotlinx.coroutines.flow.Flow

interface AppOpenAdRepository {

    val showAddEvent: Flow<Unit>

    val needWaitAddLoadFlow: Flow<Boolean>

    fun onAppCameFromBackground()

    fun onSplashSuccess()

    fun getAd(): AppOpenAdPlatformWrapper?

    fun clearAndReload()

}