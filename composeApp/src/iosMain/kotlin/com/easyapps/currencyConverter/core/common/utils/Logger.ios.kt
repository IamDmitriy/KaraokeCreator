package com.easyapps.currencyConverter.core.common.utils

import com.easyapps.currencyConverter.core.common.isDebug
import kotlin.experimental.ExperimentalNativeApi

@OptIn(ExperimentalNativeApi::class)
actual fun log(message: Any?, tag: String) {
    if (!isDebug()) return
    println("$tag: $message")
}