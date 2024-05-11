package com.easyapps.currencyConverter.data.repository.language

import com.easyapps.currencyConverter.core.common.language.Language
import kotlinx.coroutines.flow.StateFlow


interface LanguageRepository {

    val languageFlow: StateFlow<Language>

    fun getCurLanguage(): Language
    fun setLanguage(code: String)
    fun availableLanguages(): List<Language>
}