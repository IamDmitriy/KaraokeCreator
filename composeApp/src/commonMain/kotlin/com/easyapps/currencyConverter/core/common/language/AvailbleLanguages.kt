package com.easyapps.currencyConverter.core.common.language

const val DEFAULT_LANGUAGE_CODE = "en"

val availableLanguages = listOf(
    Language(
        code = "bn",
        nativeName = "বাংলা",
        defaultName = "Bengali"
    ),
    Language(
        code = "cn",
        nativeName = "中文",
        defaultName = "Chinese"
    ),
    Language(
        code = "en",
        nativeName = "English",
        defaultName = "English"
    ),
    Language(
        code = "hi",
        nativeName = "हिन्दी",
        defaultName = "Hindi"
    ),
    Language(
        code = "pt",
        nativeName = "Português",
        defaultName = "Portuguese"
    ),
    Language(
        code = "ru",
        nativeName = "Русский",
        defaultName = "Russian"
    ),
    Language(
        code = "es",
        nativeName = "Español",
        defaultName = "Spanish"
    )
)

val defaultLanguage = availableLanguages.find {
    it.code.equals(other = DEFAULT_LANGUAGE_CODE, ignoreCase = true)
}!!