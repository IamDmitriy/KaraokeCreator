package com.easyapps.currencyConverter.ui.main.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.easyapps.currencyConverter.core.common.isAnyTestVersion
import com.easyapps.currencyConverter.ui.information.InformationScreen
import com.easyapps.currencyConverter.ui.languageSettings.LanguageSettingsScreen
import com.easyapps.currencyConverter.ui.main.InformationDestination
import com.easyapps.currencyConverter.ui.main.LanguageSettingsDestination
import com.easyapps.currencyConverter.ui.main.PremiumDestination
import com.easyapps.currencyConverter.ui.main.RatesDestination
import com.easyapps.currencyConverter.ui.main.TestBillingDestination
import com.easyapps.currencyConverter.ui.main.TestYandexAdsDestination
import com.easyapps.currencyConverter.ui.main.ThemeSettingsDestination
import com.easyapps.currencyConverter.ui.main.defaultMainDestination
import com.easyapps.currencyConverter.ui.premium.PremiumScreen
import com.easyapps.currencyConverter.ui.rates2.RatesScreen2
import com.easyapps.currencyConverter.ui.testBilling.TestBillingScreen
import com.easyapps.currencyConverter.ui.testYandexAds.TestYandexAdsScreen
import com.easyapps.currencyConverter.ui.themeSettings.ThemeSettingsScreen


@Composable
fun MainGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = defaultMainDestination.route // TODO потом сделать курсы
    ) {

        composable(
            route = RatesDestination.route
        ) {
            RatesScreen2(paddingValues = paddingValues)
        }

        composable(
            route = ThemeSettingsDestination.route
        ) {
            ThemeSettingsScreen(
                modifier = Modifier
                    .padding(paddingValues = paddingValues)
            )
        }

        composable(
            route = LanguageSettingsDestination.route
        ) {
            LanguageSettingsScreen(
                modifier = Modifier
                    .padding(paddingValues = paddingValues)
            )
        }

        composable(
            route = PremiumDestination.route,
        ) {
            PremiumScreen(
                modifier = Modifier
                    .padding(paddingValues = paddingValues)
            )
        }

        composable(
            route = InformationDestination.route
        ) {
            InformationScreen(
                modifier = Modifier
                    .padding(paddingValues = paddingValues),
                onNavToPremiumClicked = {
                    navController.navigate(
                        route = PremiumDestination.route
                    )
                }
            )
        }

        if (isAnyTestVersion) {
            composable(
                route = TestYandexAdsDestination.route,
            ) {
                TestYandexAdsScreen(
                    modifier = Modifier
                        .padding(paddingValues = paddingValues)
                )
            }

            composable(
                route = TestBillingDestination.route
            ) {
                TestBillingScreen(
                    modifier = Modifier
                        .padding(paddingValues = paddingValues)
                )
            }
        }
    }
}