package com.easyapps.currencyConverter.ui.languageSettings

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.language.Language
import com.easyapps.currencyConverter.data.repository.language.LanguageRepository
import com.easyapps.currencyConverter.ui.languageSettings.components.LanguageItemUiState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlin.coroutines.CoroutineContext

class LanguageSettingsViewModel(
    private val languageRepository: LanguageRepository
) : LanguageScreenListener, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    val uiStateFlow: StateFlow<LanguageSettingsUiState> = languageRepository.languageFlow.map {
        map(
            curLanguage = it,
            languages = languageRepository.availableLanguages()
        )
    }.stateIn(
        scope = this,
        started = SharingStarted.WhileSubscribed(),
        initialValue = LanguageSettingsUiState(
            items = emptyList()
        )
    )

    init {

    }

    private fun map(
        curLanguage: Language,
        languages: List<Language>
    ): LanguageSettingsUiState {
        return LanguageSettingsUiState(languages.map {
            LanguageItemUiState(
                it,
                curLanguage == it
            )
        })

    }

    override fun selectLanguge(code: String) {
        languageRepository.setLanguage(code = code)
    }

}