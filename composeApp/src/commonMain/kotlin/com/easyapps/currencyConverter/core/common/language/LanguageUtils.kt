package com.easyapps.currencyConverter.core.common.language

import com.easyapps.currencyConverter.di.KoinHelper

fun String.toLanguageMap(language: Language): Map<String, String> {
    return mapOf(language.code to this)
}

fun <T> Map<String, T>.getLanguageValue(language: Language): T? {
    return this[language.code]
        ?: this[DEFAULT_LANGUAGE_CODE]
}

fun <T> Map<String, T>.getLanguageValue(): T? {
    val language = KoinHelper.getLanguageRepository().getCurLanguage()
    return this[language.code]
        ?: this[DEFAULT_LANGUAGE_CODE]
}

expect fun setPlatformLanguage(code: String)