package com.easyapps.currencyConverter.ui.themeSettings

import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor

interface ThemeSettingsScreenListener {

    fun selectDarkMode(darkMode: DarkMode)

    fun selectDynamicColor(isDynamicColor: Boolean)

    fun selectThemeColor(themeColor: ThemeColor)

}