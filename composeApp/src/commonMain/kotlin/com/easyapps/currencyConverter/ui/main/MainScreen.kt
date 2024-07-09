package com.easyapps.currencyConverter.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.ui.rates.RatesScreen

@Composable
fun MainScreen(
    onSystemUIStateChanged: (systemUIState: SystemUIState) -> Unit
) {
    LaunchedEffect(Unit) {
        onSystemUIStateChanged(
            SystemUIState(
                isLightContent = true
            )
        )
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "drawer content"
                )
            }
        }
    ) {
        MainGraph(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background),
            navController = rememberNavController()
        )
        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.primary,
        ) { paddingValues ->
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