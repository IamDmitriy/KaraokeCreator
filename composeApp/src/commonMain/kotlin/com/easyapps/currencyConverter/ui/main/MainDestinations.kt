package com.easyapps.currencyConverter.ui.main

import com.easyapps.currencyConverter.core.ui.navigation.Destination

interface MainDestination : Destination {

    val toolbarType: ToolbarType

}

enum class ToolbarType {
    SEARCH_BAR,
    DEFAULT_TOOL_BAR
}

data object RatesDestination : Destination {
    override val route: String = "rates"
}

data object LanguageSettingsDestination : Destination {
    override val route: String = "languageSettings"
}

data object ThemeSettingsDestination : Destination {
    override val route: String = "themeSettings"
}

data object PremiumDestination : Destination {
    override val route: String = "premium"
}

data object InformationDestination : Destination {
    override val route: String = "information"
}

val destinations = listOf(
    RatesDestination,
    LanguageSettingsDestination,
    ThemeSettingsDestination,
    PremiumDestination,
    InformationDestination
)

val defaultDestination = RatesDestination