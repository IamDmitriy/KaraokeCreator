package com.easyapps.currencyConverter.ui.languageSettings

import androidx.lifecycle.ViewModel
import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.language.Language
import com.easyapps.currencyConverter.data.repository.language.LanguageRepository
import com.easyapps.currencyConverter.ui.languageSettings.components.LanguageItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlin.coroutines.CoroutineContext

class LanguageSettingsViewModel(
    private val languageRepository: LanguageRepository
) : ViewModel(), LanguageScreenListener, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    val uiStateFlow: StateFlow<LanguageSettingsUIState> = languageRepository.languageFlow.map {
        map(
            curLanguage = it,
            languages = languageRepository.availableLanguages()
        )
    }.stateIn(
        scope = this,
        started = SharingStarted.WhileSubscribed(),
        initialValue = LanguageSettingsUIState(
            items = emptyList()
        )
    )

    private fun map(
        curLanguage: Language,
        languages: List<Language>
    ): LanguageSettingsUIState {
        return LanguageSettingsUIState(
            languages.map {
                LanguageItem(
                    language = it,
                    isSelected = curLanguage == it
                )
            }
        )
    }

    override fun selectLanguge(code: String) {
        languageRepository.setLanguage(code = code)
    }

}