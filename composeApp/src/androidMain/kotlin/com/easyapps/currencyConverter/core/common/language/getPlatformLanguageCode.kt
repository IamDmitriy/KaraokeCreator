package com.easyapps.currencyConverter.core.common.language

import java.util.Locale

actual fun getPlatformLanguageCode(): String {
    val locale = Locale.getDefault()
    return locale.language
}