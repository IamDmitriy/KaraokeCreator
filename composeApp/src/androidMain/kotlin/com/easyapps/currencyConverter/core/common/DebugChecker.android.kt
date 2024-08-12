package com.easyapps.currencyConverter.core.common

import com.easyapps.currencyConverter.BuildConfig

actual fun isDebug(): Boolean {
    return BuildConfig.DEBUG
}

actual fun isDev(): Boolean {
    return BuildConfig.IS_DEV
}