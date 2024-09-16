package com.easyapps.currencyConverter.data.repository.appOpenAdd

import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.di.AndroidKoinHelper
import com.easyapps.currencyConverter.model.ADS_DEBUG_TAG
import com.easyapps.currencyConverter.model.APP_OPEN_AD_DEBUG_TAG
import com.yandex.mobile.ads.appopenad.AppOpenAd
import com.yandex.mobile.ads.appopenad.AppOpenAdLoadListener
import com.yandex.mobile.ads.appopenad.AppOpenAdLoader
import com.yandex.mobile.ads.common.AdRequestConfiguration
import com.yandex.mobile.ads.common.AdRequestError
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

actual class AppOpenAdPlatformLoader actual constructor() {

    private var appOpenAd: AppOpenAd? = null

    private val appOpenAdLoader: AppOpenAdLoader =
        AppOpenAdLoader(AndroidKoinHelper.getApplication()).apply {
            val appOpenAdLoadListener = object : AppOpenAdLoadListener {
                override fun onAdLoaded(appOpenAd: AppOpenAd) {
                    log("appOpenAd = $appOpenAd", ADS_DEBUG_TAG)
                    this@AppOpenAdPlatformLoader.appOpenAd = appOpenAd
                    _hasAdFlow.value = Resource.success(data = true)
                }

                override fun onAdFailedToLoad(error: AdRequestError) {
                    log("onAdFailedToLoad = $error", ADS_DEBUG_TAG)
                    _hasAdFlow.value = Resource.error(Exception(error.description))
                }
            }
            setAdLoadListener(appOpenAdLoadListener)
        }

    private val _hasAdFlow: MutableStateFlow<Resource<Boolean?>> = MutableStateFlow(
        value = Resource.success(null)
    )
    actual val hasAdFlow: StateFlow<Resource<Boolean?>> = _hasAdFlow

    actual fun getAd(): AppOpenAdPlatformWrapper? {
        return appOpenAd?.let { AppOpenAdPlatformWrapper(it) }
    }

    actual fun clearAndLoad(adId: String) {
        clear()
        load(adId = adId)
    }

    private fun load(adId: String) {
        // Работа с SDK должна происходить в главном потоке
        MainScope().launch {
            runCatching {
                val adRequestConfiguration = AdRequestConfiguration.Builder(adId).build()
                _hasAdFlow.value = Resource.loading()
                appOpenAdLoader.loadAd(adRequestConfiguration)
            }.onFailure {
                log(it.toString(), APP_OPEN_AD_DEBUG_TAG)
                _hasAdFlow.value = Resource.error(it)
            }
        }
    }

    actual fun clear() {
        _hasAdFlow.value = Resource.success(data = null)
        appOpenAd?.setAdEventListener(null)
        appOpenAd = null
    }

}