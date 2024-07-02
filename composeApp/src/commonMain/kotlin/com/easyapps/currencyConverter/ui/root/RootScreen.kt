package com.easyapps.currencyConverter.ui.root

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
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
fun RootGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = SplashScreenDestination.route
    ) {
        composable(
            route = SplashScreenDestination.route
        ) {
            SplashScreen(
                onSuccess = {
                    // TODO проверить кейс, когда сплеш надо скипнуть очень быстро
                    // фактически сразу, когда у нас уже есть данные для отображения
                    navController.navigate(
                        route = MainScreenDestination.route
                    )
                }
            )
        }

        composable(
            route = MainScreenDestination.route
        ) {
            Text(
                text = "MainScreenDestination"
            )
        }

    }
}