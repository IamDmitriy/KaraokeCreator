package com.easyapps.currencyConverter.ui.main

import com.easyapps.currencyConverter.core.ui.navigation.Destination
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.information
import currencyconverter.composeapp.generated.resources.language
import currencyconverter.composeapp.generated.resources.premium
import currencyconverter.composeapp.generated.resources.themes_and_colors
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource

interface MainDestination : Destination {

    val toolbarType: MainToolbarType

}

data object RatesDestination : MainDestination {
    override val route: String = "rates"

    override val toolbarType: MainToolbarType = MainToolbarType.RatesSearchBar
}

data object LanguageSettingsDestination : MainDestination {
    override val route: String = "languageSettings"

    @OptIn(ExperimentalResourceApi::class)
    override val toolbarType: MainToolbarType = MainToolbarType.Default(
        title = Res.string.language
    )
}

data object ThemeSettingsDestination : MainDestination {
    override val route: String = "themeSettings"

    @OptIn(ExperimentalResourceApi::class)
    override val toolbarType: MainToolbarType = MainToolbarType.Default(
        title = Res.string.themes_and_colors
    )
}

data object PremiumDestination : MainDestination {
    override val route: String = "premium"

    @OptIn(ExperimentalResourceApi::class)
    override val toolbarType: MainToolbarType = MainToolbarType.Default(
        title = Res.string.premium
    )
}

data object InformationDestination : MainDestination {
    override val route: String = "information"

    @OptIn(ExperimentalResourceApi::class)
    override val toolbarType: MainToolbarType = MainToolbarType.Default(
        title = Res.string.information
    )
}

sealed interface MainToolbarType {
    data class Default @OptIn(ExperimentalResourceApi::class) constructor(
        val title: StringResource
    ) : MainToolbarType

    data object RatesSearchBar : MainToolbarType
}


val mainDestinations: List<MainDestination> = listOf(
    RatesDestination,
    LanguageSettingsDestination,
    ThemeSettingsDestination,
    PremiumDestination,
    InformationDestination
)

val defaultMainDestination = RatesDestination