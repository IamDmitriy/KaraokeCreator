package com.easyapps.currencyConverter.core.common.language

import platform.Foundation.NSLocale
import platform.Foundation.NSUserDefaults
import platform.Foundation.currentLocale
import platform.Foundation.languageCode

actual fun setPlatformLanguage(code: String) {
    NSUserDefaults.standardUserDefaults.setObject(listOf(code), forKey = "AppleLanguages")
}

actual fun getPlatformLanguageCode(): String {
    return NSLocale.currentLocale.languageCode
}