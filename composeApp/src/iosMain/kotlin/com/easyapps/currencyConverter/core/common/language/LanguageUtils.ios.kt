package com.easyapps.currencyConverter.core.common.language

import platform.Foundation.NSUserDefaults

actual fun setPlatformLanguage(code: String) {
    NSUserDefaults.standardUserDefaults.setObject(listOf(code), forKey = "AppleLanguages")
}