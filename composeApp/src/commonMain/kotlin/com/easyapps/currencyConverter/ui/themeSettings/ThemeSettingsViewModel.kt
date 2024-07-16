package com.easyapps.currencyConverter.ui.themeSettings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.data.repository.premium.PremiumRepository
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepository
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ThemeSettingsViewModel(
    private val themeRepository: ThemeRepository,
    private val premiumRepository: PremiumRepository
) : ViewModel(), ThemeSettingsScreenListener {

    private val isPremium: Boolean
        get() = premiumRepository.isPremium

    private val _eventFlow = MutableSharedFlow<ThemeSettingsEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    val uiStateFlow: StateFlow<ThemeSettingsUIState> = combine(
        flow = themeRepository.themeColorStateFlow,
        flow2 = themeRepository.darkModeStateFlow,
        flow3 = themeRepository.isDynamicColorEnabledStateFlow
    ) { themeColor, darkMode, isDynamicColorEnabled ->
        ThemeSettingsUIStateCreator.create(
            themeColor = themeColor,
            darkMode = darkMode,
            isDynamicColorEnabled = isDynamicColorEnabled,
            isDynamicColorAvailable = themeRepository.isDynamicColorAvailable
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = ThemeSettingsUIStateCreator.create(
            themeColor = themeRepository.themeColor,
            darkMode = themeRepository.darkMode,
            isDynamicColorEnabled = themeRepository.isDynamicColorEnabled,
            isDynamicColorAvailable = themeRepository.isDynamicColorAvailable
        )
    )

    override fun selectDarkMode(darkMode: DarkMode) {
        // Если у чела не премиум и он выбирает не дефолтный режим
        // показыаем диалог
        if (!isPremium && darkMode != themeRepository.defaultDarkMode) {
            viewModelScope.launch {
                _eventFlow.emit(ThemeSettingsEvent.OnShowPremiumDialog)
            }
            return
        }

        themeRepository.darkMode = darkMode

    }

    override fun selectDynamicColor(isDynamicColor: Boolean) {
        if (!isPremium && isDynamicColor != themeRepository.defaultIsDynamicColorEnabled) {
            viewModelScope.launch {
                _eventFlow.emit(ThemeSettingsEvent.OnShowPremiumDialog)
            }
            return
        }

        themeRepository.isDynamicColorEnabled = isDynamicColor
    }

    override fun selectThemeColor(themeColor: ThemeColor) {
        if (!isPremium && themeColor != themeRepository.defaultThemeColor) {
            viewModelScope.launch {
                _eventFlow.emit(ThemeSettingsEvent.OnShowPremiumDialog)
            }
            return
        }

        themeRepository.isDynamicColorEnabled = false
        themeRepository.themeColor = themeColor
    }

}