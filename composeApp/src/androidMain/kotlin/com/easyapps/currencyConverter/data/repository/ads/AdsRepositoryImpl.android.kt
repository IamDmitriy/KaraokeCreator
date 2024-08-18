package com.easyapps.currencyConverter.data.repository.ads

import com.easyapps.currencyConverter.di.AndroidKoinHelper
import com.yandex.mobile.ads.common.MobileAds

actual fun platformInitYandexAdsSdk(
    onCompeted: () -> Unit,
    debugIndicatorEnabled: Boolean
) {
    MobileAds.initialize(
        AndroidKoinHelper.getApplication()
    ) {
        onCompeted()
    }

    MobileAds.enableDebugErrorIndicator(debugIndicatorEnabled)
}