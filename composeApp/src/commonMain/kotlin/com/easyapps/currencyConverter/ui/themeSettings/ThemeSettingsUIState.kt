package com.easyapps.currencyConverter.ui.themeSettings

import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor

data class ThemeSettingsUIState(
    val darkMode: DarkMode,
    val themeColor: ThemeColor,
    val isDynamicColor: Boolean,
    val isDynamicColorAvailable: Boolean
)
