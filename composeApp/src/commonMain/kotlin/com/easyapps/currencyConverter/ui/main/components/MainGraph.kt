package com.easyapps.currencyConverter.ui.main.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.easyapps.currencyConverter.ui.main.InformationDestination
import com.easyapps.currencyConverter.ui.main.LanguageSettingsDestination
import com.easyapps.currencyConverter.ui.main.PremiumDestination
import com.easyapps.currencyConverter.ui.main.RatesDestination
import com.easyapps.currencyConverter.ui.main.ThemeSettingsDestination
import com.easyapps.currencyConverter.ui.themeSettings.ThemeSettingsScreen

@Composable
fun MainGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = ThemeSettingsDestination.route // TODO потом сделать курсы
    ) {

        composable(
            route = RatesDestination.route
        ) {
            Text("RatesDestination.route")
        }

        composable(
            route = ThemeSettingsDestination.route
        ) {
            ThemeSettingsScreen()
        }

        composable(
            route = LanguageSettingsDestination.route
        ) {
            Text("LanguageSettingsDestination")
        }

        composable(
            route = PremiumDestination.route
        ) {
            Text("PremiumDestination")
        }

        composable(
            route = InformationDestination.route
        ) {
            Text("InformationDestination")
        }
    }
}