package com.easyapps.currencyConverter.ui.main

import com.easyapps.currencyConverter.core.common.textWrapper.StringResTextWrapper
import com.easyapps.currencyConverter.data.repository.appVersion.AppVersion
import com.easyapps.currencyConverter.ui.main.components.menuItem.DividerMenuItem
import com.easyapps.currencyConverter.ui.main.components.menuItem.HeaderMenuItem
import com.easyapps.currencyConverter.ui.main.components.menuItem.LabelMenuItem
import com.easyapps.currencyConverter.ui.main.components.menuItem.MenuItem
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.app_name
import currencyconverter.composeapp.generated.resources.converter
import currencyconverter.composeapp.generated.resources.ic_cash
import currencyconverter.composeapp.generated.resources.ic_web
import currencyconverter.composeapp.generated.resources.language
import currencyconverter.composeapp.generated.resources.version
import org.jetbrains.compose.resources.ExperimentalResourceApi

@OptIn(ExperimentalResourceApi::class)
object MainUIStateCreator {

    fun create(
        selectedRoute: String,
        appVersion: AppVersion
    ): MainUIState {
        return MainUIState(
            menuItems = listOf(
                HeaderMenuItem(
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
                    icon = Res.drawable.ic_web,
                    label = Res.string.language,
                    isSelected = ThemeSettingsDestination.route == selectedRoute,
                    menuItemEvent = MainScreenEvent.OnNavigate(
                        route = ThemeSettingsDestination.route
                    )
                ),
                MenuItem(
                    itemId = "share_app",
                    icon = Res.drawable.ic_web,
                    label = Res.string.language,
                    isSelected = false,
                    menuItemEvent = MainScreenEvent.ShareText(
                        text = "todo dynamic link from config"
                    )
                ),
                MenuItem(
                    itemId = PremiumDestination.route,
                    icon = Res.drawable.ic_web,
                    label = Res.string.language,
                    isSelected = PremiumDestination.route == selectedRoute,
                    menuItemEvent = MainScreenEvent.OnNavigate(
                        route = PremiumDestination.route
                    )
                ),
                MenuItem(
                    itemId = InformationDestination.route,
                    icon = Res.drawable.ic_web,
                    label = Res.string.language,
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

