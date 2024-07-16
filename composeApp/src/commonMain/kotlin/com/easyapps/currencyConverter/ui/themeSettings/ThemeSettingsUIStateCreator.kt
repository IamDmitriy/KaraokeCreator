package com.easyapps.currencyConverter.ui.themeSettings

import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor

object ThemeSettingsUIStateCreator {

    fun create(
        darkMode: DarkMode,
        themeColor: ThemeColor,
        isDynamicColorEnabled: Boolean,
        isDynamicColorAvailable: Boolean
    ): ThemeSettingsUIState {
        return ThemeSettingsUIState(
            darkMode = darkMode,
            themeColor = themeColor,
            isDynamicColor = isDynamicColorEnabled,
            isDynamicColorAvailable = isDynamicColorAvailable
        )
    }

}