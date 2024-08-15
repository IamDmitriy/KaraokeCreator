package com.easyapps.currencyConverter.core.common

import platform.Foundation.NSBundle
import kotlin.experimental.ExperimentalNativeApi

@OptIn(ExperimentalNativeApi::class)
actual fun isDebug(): Boolean {
    return Platform.isDebugBinary
}

private val isDevIOS: Boolean by lazy {
    NSBundle.mainBundle.infoDictionary?.get("isDev") as Boolean //
}

actual fun isDev(): Boolean {
    return isDevIOS
}