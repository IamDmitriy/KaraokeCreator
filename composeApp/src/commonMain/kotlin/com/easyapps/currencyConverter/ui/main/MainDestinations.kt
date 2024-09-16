package com.easyapps.currencyConverter.ui.main

import com.easyapps.currencyConverter.core.ui.navigation.Destination
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.information
import currencyconverter.composeapp.generated.resources.language
import currencyconverter.composeapp.generated.resources.premium
import currencyconverter.composeapp.generated.resources.test_billing
import currencyconverter.composeapp.generated.resources.test_yandex_ads
import currencyconverter.composeapp.generated.resources.themes_and_colors
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource

interface MainDestination : Destination {

    val mainToolBar: MainToolbar

}

data object RatesDestination : MainDestination {
    override val route: String = "rates"

    @OptIn(ExperimentalResourceApi::class)
    override val mainToolBar: MainToolbar = MainToolbar(
        title = null,
        type = MainToolbar.Type.RATES_SEARCH_BAR
    )
}

data object LanguageSettingsDestination : MainDestination {
    override val route: String = "languageSettings"

    @OptIn(ExperimentalResourceApi::class)
    override val mainToolBar: MainToolbar = MainToolbar(
        title = Res.string.language,
        type = MainToolbar.Type.DEFAULT
    )
}

data object ThemeSettingsDestination : MainDestination {
    override val route: String = "themeSettings"

    @OptIn(ExperimentalResourceApi::class)
    override val mainToolBar: MainToolbar = MainToolbar(
        title = Res.string.themes_and_colors,
        type = MainToolbar.Type.DEFAULT
    )
}

data object PremiumDestination : MainDestination {
    override val route: String = "premium"

    @OptIn(ExperimentalResourceApi::class)
    override val mainToolBar: MainToolbar = MainToolbar(
        title = Res.string.premium,
        type = MainToolbar.Type.DEFAULT
    )
}

data object InformationDestination : MainDestination {
    override val route: String = "information"

    @OptIn(ExperimentalResourceApi::class)
    override val mainToolBar: MainToolbar = MainToolbar(
        title = Res.string.information,
        type = MainToolbar.Type.DEFAULT
    )
}

data object TestYandexAdsDestination : MainDestination {
    override val route: String = "test_yandex_ads"

    @OptIn(ExperimentalResourceApi::class)
    override val mainToolBar: MainToolbar = MainToolbar(
        title = Res.string.test_yandex_ads,
        type = MainToolbar.Type.DEFAULT
    )
}

data object TestBillingDestination : MainDestination {
    override val route: String = "test_billing"

    @OptIn(ExperimentalResourceApi::class)
    override val mainToolBar: MainToolbar = MainToolbar(
        title = Res.string.test_billing,
        type = MainToolbar.Type.DEFAULT
    )
}


data class MainToolbar @OptIn(ExperimentalResourceApi::class) constructor(
    val title: StringResource?,
    val type: Type
) {

    enum class Type {
        DEFAULT,
        RATES_SEARCH_BAR
    }
}


val mainDestinations: List<MainDestination> = listOf(
    RatesDestination,
    LanguageSettingsDestination,
    ThemeSettingsDestination,
    PremiumDestination,
    InformationDestination,
    TestYandexAdsDestination
)

val defaultMainDestination = RatesDestination