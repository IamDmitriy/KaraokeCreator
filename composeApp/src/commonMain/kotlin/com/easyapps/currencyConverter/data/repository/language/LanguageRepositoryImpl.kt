package com.easyapps.currencyConverter.data.repository.language

import androidx.compose.ui.text.intl.Locale
import com.easyapps.currencyConverter.core.common.language.Language
import com.easyapps.currencyConverter.core.common.language.availableLanguages
import com.easyapps.currencyConverter.core.common.language.setPlatformLanguage
import kotlinx.coroutines.flow.MutableStateFlow

class LanguageRepositoryImpl : LanguageRepository {

    override val languageFlow: MutableStateFlow<Language> =
        MutableStateFlow(
            value = getCurLanguage()
        )

    override fun getCurLanguage(): Language {
        return Language(code = Locale.current.language)
    }

    override fun availableLanguages(): List<Language> {
        return availableLanguages
    }

    override fun setLanguage(code: String) {
        setPlatformLanguage(code)
        languageFlow.value = getCurLanguage()
    }
}