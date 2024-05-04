package com.easyapps.currencyConverter.core.common

import kotlin.experimental.ExperimentalNativeApi

@OptIn(ExperimentalNativeApi::class)
actual fun isDebug(): Boolean {
    return Platform.isDebugBinary
}