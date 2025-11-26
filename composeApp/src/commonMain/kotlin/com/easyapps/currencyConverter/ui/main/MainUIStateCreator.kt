package com.easyapps.currencyConverter.ui.main

import com.easyapps.currencyConverter.core.common.isAnyTestVersion
import com.easyapps.currencyConverter.core.common.textWrapper.StringResTextWrapper
import com.easyapps.currencyConverter.data.repository.appVersion.AppVersion
import com.easyapps.currencyConverter.ui.main.components.menuItem.DividerMenuItem
import com.easyapps.currencyConverter.ui.main.components.menuItem.HeadlineMenuItem
import com.easyapps.currencyConverter.ui.main.components.menuItem.LabelMenuItem
import com.easyapps.currencyConverter.ui.main.components.menuItem.MenuItem
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.app_name
import currencyconverter.composeapp.generated.resources.converter
import currencyconverter.composeapp.generated.resources.ic_cash
import currencyconverter.composeapp.generated.resources.ic_info
import currencyconverter.composeapp.generated.resources.ic_pallete
import currencyconverter.composeapp.generated.resources.ic_share
import currencyconverter.composeapp.generated.resources.ic_web
import currencyconverter.composeapp.generated.resources.information
import currencyconverter.composeapp.generated.resources.language
import currencyconverter.composeapp.generated.resources.share
import currencyconverter.composeapp.generated.resources.test_billing
import currencyconverter.composeapp.generated.resources.test_yandex_ads
import currencyconverter.composeapp.generated.resources.themes_and_colors
import currencyconverter.composeapp.generated.resources.version
import org.jetbrains.compose.resources.ExperimentalResourceApi

@OptIn(ExperimentalResourceApi::class)
object MainUIStateCreator {

    fun create(
        selectedRoute: String,
        appVersion: AppVersion,
        bannerId: String?
    ): MainUIState {
        return MainUIState(
            bannerId = bannerId,
            menuItems = listOfNotNull(
                HeadlineMenuItem(
                    textTW = StringResTextWrapper(Res.string.app_name)
                ),
                MenuItem(
                    itemId = RatesDestination.route,
                    icon = Res.drawable.ic_cash,
                    label = Res.string.converter,
                    isSelected = RatesDestination.route == selectedRoute,
                    menuItemEvent = MainScreenEvent.OnNavigate(
                        route = RatesDestination.route
                    )
                ),
                MenuItem(
                    itemId = LanguageSettingsDestination.route,
                    icon = Res.drawable.ic_web,
                    label = Res.string.language,
                    isSelected = LanguageSettingsDestination.route == selectedRoute,
                    menuItemEvent = MainScreenEvent.OnNavigate(
                        route = LanguageSettingsDestination.route
                    )
                ),
                MenuItem(
                    itemId = ThemeSettingsDestination.route,
                    icon = Res.drawable.ic_pallete,
                    label = Res.string.themes_and_colors,
                    isSelected = ThemeSettingsDestination.route == selectedRoute,
                    menuItemEvent = MainScreenEvent.OnNavigate(
                        route = ThemeSettingsDestination.route
                    )
                ),
                MenuItem(
                    itemId = "share_app",
                    icon = Res.drawable.ic_share,
                    label = Res.string.share,
                    isSelected = false,
                    menuItemEvent = MainScreenEvent.ShareText(
                        text = "todo dynamic link from config"
                    )
                ),
                /*                MenuItem(
                                    itemId = PremiumDestination.route,
                                    icon = Res.drawable.ic_crown,
                                    label = Res.string.premium,
                                    isSelected = PremiumDestination.route == selectedRoute,
                                    menuItemEvent = MainScreenEvent.OnNavigate(
                                        route = PremiumDestination.route
                                    )
                                ),*/
                if (isAnyTestVersion) MenuItem(
                    itemId = TestYandexAdsDestination.route,
                    icon = Res.drawable.ic_info,
                    label = Res.string.test_yandex_ads,
                    isSelected = TestYandexAdsDestination.route == selectedRoute,
                    menuItemEvent = MainScreenEvent.OnNavigate(
                        route = TestYandexAdsDestination.route
                    )
                ) else null,
                if (isAnyTestVersion) MenuItem(
                    itemId = TestBillingDestination.route,
                    icon = Res.drawable.ic_info,
                    label = Res.string.test_billing,
                    isSelected = TestBillingDestination.route == selectedRoute,
                    menuItemEvent = MainScreenEvent.OnNavigate(
                        route = TestBillingDestination.route
                    )
                ) else null,
                MenuItem(
                    itemId = InformationDestination.route,
                    icon = Res.drawable.ic_info,
                    label = Res.string.information,
                    isSelected = InformationDestination.route == selectedRoute,
                    menuItemEvent = MainScreenEvent.OnNavigate(
                        route = InformationDestination.route
                    )
                ),
                DividerMenuItem(
                    itemId = 0
                ),
                LabelMenuItem(
                    itemId = 0,
                    textTW = StringResTextWrapper(
                        res = Res.string.version,
                        args = listOf(appVersion.name)
                    )
                )
            )
        )
    }
}

