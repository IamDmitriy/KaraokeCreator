package com.easyapps.currencyConverter.data.repository.language

import com.easyapps.currencyConverter.core.common.language.Language


interface LanguageRepository {
    fun getCurLanguage(): Language
}