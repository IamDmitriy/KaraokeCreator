package com.easyapps.currencyConverter.data.repository.language

import androidx.compose.ui.text.intl.Locale
import com.easyapps.currencyConverter.core.common.language.Language
import com.easyapps.currencyConverter.core.common.language.availableLanguages
import com.easyapps.currencyConverter.core.common.language.defaultLanguage
import com.easyapps.currencyConverter.core.common.language.setPlatformLanguage
import com.russhwolf.settings.Settings
import kotlinx.coroutines.flow.MutableStateFlow

class LanguageRepositoryImpl(
    private val settings: Settings
) : LanguageRepository {

    companion object {
        const val CURRENT_LANGUAGE_CODE_KEY = "lri_current_language_code"
    }

    override val languageFlow: MutableStateFlow<Language>

    init {
        val code = settings
            .getStringOrNull(CURRENT_LANGUAGE_CODE_KEY)
            ?: Locale.current.language

        val language = availableLanguages.find {
            it.code.equals(other = code, ignoreCase = true)
        } ?: defaultLanguage

        languageFlow = MutableStateFlow(language)
    }

    override fun getCurLanguage(): Language {
        return languageFlow.value
    }

    override fun availableLanguages(): List<Language> {
        return availableLanguages
    }

    override fun setLanguage(code: String) {
        val language = availableLanguages.find {
            it.code.equals(other = code, ignoreCase = true)
        } ?: return

        languageFlow.value = language

        settings.putString(CURRENT_LANGUAGE_CODE_KEY, code)
        setPlatformLanguage(code = code)
    }
}