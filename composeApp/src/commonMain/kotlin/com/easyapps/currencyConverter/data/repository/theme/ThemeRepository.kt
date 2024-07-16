package com.easyapps.currencyConverter.data.repository.theme

import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import kotlinx.coroutines.flow.StateFlow

interface ThemeRepository {

    val defaultDarkMode: DarkMode
    val defaultThemeColor: ThemeColor
    val defaultIsDynamicColorEnabled: Boolean

    val isDynamicColorAvailable: Boolean

    var isDynamicColorEnabled: Boolean
    val isDynamicColorEnabledStateFlow: StateFlow<Boolean>

    var darkMode: DarkMode
    val darkModeStateFlow: StateFlow<DarkMode>

    var themeColor: ThemeColor
    val themeColorStateFlow: StateFlow<ThemeColor>

}