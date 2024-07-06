package com.easyapps.currencyConverter.ui.root

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.SPLASH_SCREEN_DEBUG_TAG
import com.easyapps.currencyConverter.ui.main.MainScreen
import com.easyapps.currencyConverter.ui.splash.SplashScreen

@Composable
fun RootScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        val navController = rememberNavController()

        RootGraph(
            navController = navController
        )
    }
}

@Composable
fun RootGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = SplashScreenDestination.route
    ) {
        composable(
            route = SplashScreenDestination.route
        ) {
            SplashScreen(
                onSuccess = {
                    log("onSuccess", SPLASH_SCREEN_DEBUG_TAG)
                    navController.navigate(
                        route = MainScreenDestination.route
                    ) {
                        popUpTo(SplashScreenDestination.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(
            route = MainScreenDestination.route
        ) {
            MainScreen()
        }

    }
}