package com.easyapps.currencyConverter.core.common.language

fun String?.toLanguageMap(language: Language): Map<String?, String?>? {
    this ?: return null

    return mapOf(language.code to this)
}

fun <T> Map<String?, T>?.getLanguageValue(language: Language): T? {
    this ?: return null

    return this[language.code]
    // TODO прокачать метод
    /*  ?: this[language.supportedLanguage.defaultRemoteKey]
      ?: this[DEFAULT_LANGUAGE.remoteKey]*/
}

fun <T> Map<String, T>.getLanguageValue(language: Language): T? {

    return this[language.code]
    // TODO прокачать метод
    /*  ?: this[language.supportedLanguage.defaultRemoteKey]
      ?: this[DEFAULT_LANGUAGE.remoteKey]*/
}

expect fun getPlatformLanguageCode(): String