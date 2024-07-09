package com.easyapps.currencyConverter.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.easyapps.currencyConverter.ui.rates.RatesScreen
import com.easyapps.currencyConverter.ui.splash.SystemUIConfig
import com.easyapps.currencyConverter.ui.theme.colors.LocalSystemUI
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme

@Composable
fun MainScreen() {
    LocalSystemUI.current.setSystemUIConfig(
        systemUIConfig = SystemUIConfig(
            isLightContent = CustomTheme.colors.isDark,
            statusBarColor = MaterialTheme.colorScheme.primary,
            navigationBarColor = MaterialTheme.colorScheme.primary,
        )
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            MainGraph(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues = paddingValues)
                    .background(color = MaterialTheme.colorScheme.background),
                navController = rememberNavController()
            )
        }
    }
}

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
            RatesScreen()
        }

        composable(
            route = ThemeSettingsDestination.route
        ) {
            Text("ThemeSettingsDestination")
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