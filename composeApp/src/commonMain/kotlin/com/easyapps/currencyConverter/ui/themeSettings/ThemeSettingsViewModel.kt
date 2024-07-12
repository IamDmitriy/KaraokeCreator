package com.easyapps.currencyConverter.ui.themeSettings

import androidx.lifecycle.ViewModel
import com.easyapps.currencyConverter.data.repository.premium.PremiumRepository
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ThemeSettingsViewModel(
    themeRepository: ThemeRepository,
    premiumRepository: PremiumRepository
) : ViewModel(), ThemeSettingsScreenListener {

    val uiStateFlow: StateFlow<ThemeSettingsUIState> =
        MutableStateFlow(value = ThemeSettingsUIState())

}