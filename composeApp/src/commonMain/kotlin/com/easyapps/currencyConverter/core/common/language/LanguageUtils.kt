package com.easyapps.currencyConverter.core.common.language

fun String.toLanguageMap(language: Language): Map<String, String> {
    return mapOf(language.code to this)
}

fun <T> Map<String, T>.getLanguageValue(language: Language): T? {
    return this[language.code]
        ?: this[DEFAULT_LANGUAGE_CODE]
}

expect fun getPlatformLanguageCode(): String

expect fun setPlatformLanguage(code: String)