package com.easyapps.currencyConverter.core.common.models

enum class Platform(
    val stringValue: String
) {
    IOS(stringValue = "ios"),
    ANDROID(stringValue = "android");

    companion object {
        fun getBy(string: String?): Platform? {
            return entries.find { it.stringValue.equals(other = string, ignoreCase = true) }
        }
    }
}

expect val currentPlatform: Platform