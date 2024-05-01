package com.easyapps.currencyConverter.core.common.language

import platform.Foundation.NSLocale
import platform.Foundation.currentLocale
import platform.Foundation.languageCode

actual fun getPlatformLanguageCode(): String {
    val locale = NSLocale.currentLocale
    return locale.languageCode
}