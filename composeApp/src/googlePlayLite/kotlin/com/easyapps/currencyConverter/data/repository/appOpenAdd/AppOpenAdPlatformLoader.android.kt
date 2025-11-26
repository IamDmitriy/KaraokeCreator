package com.easyapps.currencyConverter.data.repository.appOpenAdd

import com.easyapps.currencyConverter.core.common.resource.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

actual class AppOpenAdPlatformLoader actual constructor() {
    actual val hasAdFlow: StateFlow<Resource<Boolean?>> = MutableStateFlow(
        value = Resource.success(data = null)
    )

    actual fun getAd(): AppOpenAdPlatformWrapper? {
        return null
    }

    actual fun clearAndLoad(adId: String) {
    }

    actual fun clear() {
    }
}