package com.easyapps.currencyConverter.data.repository.appOpenAdd

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

actual class AppOpenAdPlatformLoader actual constructor() {
    actual val hasAdFlow: StateFlow<Boolean> = MutableStateFlow(value = false)

    actual fun getAd(): AppOpenAdPlatformWrapper? = null

    actual fun clearAndLoad(adId: String) = Unit

    actual fun clear() = Unit

}