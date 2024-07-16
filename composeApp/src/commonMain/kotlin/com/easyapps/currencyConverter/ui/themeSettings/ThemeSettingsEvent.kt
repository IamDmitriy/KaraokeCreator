package com.easyapps.currencyConverter.ui.themeSettings

sealed interface ThemeSettingsEvent {

    data object OnShowPremiumDialog : ThemeSettingsEvent

}