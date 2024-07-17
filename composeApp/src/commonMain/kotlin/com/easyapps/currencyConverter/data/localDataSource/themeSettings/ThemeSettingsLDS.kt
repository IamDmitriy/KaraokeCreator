package com.easyapps.currencyConverter.data.localDataSource.themeSettings

import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import kotlinx.coroutines.flow.StateFlow

interface ThemeSettingsLDS {

    var isDynamicColorEnabled: Boolean
    val isDynamicColorEnabledStateFlow: StateFlow<Boolean>

    var darkMode: DarkMode
    val darkModeStateFlow: StateFlow<DarkMode>

    var themeColor: ThemeColor
    val themeColorStateFlow: StateFlow<ThemeColor>

    fun reset()
}