package com.easyapps.currencyConverter.data.repository.appOpenAdd

import com.easyapps.currencyConverter.core.common.resource.Resource
import kotlinx.coroutines.flow.StateFlow

expect class AppOpenAdPlatformLoader() {

    val hasAdFlow: StateFlow<Resource<Boolean?>>

    fun getAd(): AppOpenAdPlatformWrapper?

    fun clearAndLoad(adId: String)

    fun clear()

}