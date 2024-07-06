package com.easyapps.currencyConverter.ui.themeSettings

import androidx.lifecycle.ViewModel
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepository
import kotlinx.coroutines.flow.StateFlow

class ThemeSettingsViewModel(
    themeRepository: ThemeRepository
) : ViewModel(), ThemeSettingsScreenListener {

    val uiStateFlow: StateFlow<ThemeSettingsUIState> = TODO()

}