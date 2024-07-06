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
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.ui.navigation.Destination
import com.easyapps.currencyConverter.di.KoinHelper
import com.easyapps.currencyConverter.model.SPLASH_SCREEN_DEBUG_TAG
import com.easyapps.currencyConverter.ui.splash.SplashScreen
import kotlin.random.Random

@Composable
fun RootScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        val navController = rememberNavController()

        RootGraph(
            navController = navController,
            // TODO тут скорее всего будет трабла что репо в первый момент держит лоадинг без данных
            // Вероятно надо просто дать сплешу промелькнуть и ничего страшного
            startDestination = if (KoinHelper.getRatesRepository().hasData()) {
                MainScreenDestination
            } else {
                SplashScreenDestination
            }
        )
    }
}

@Composable
fun RootGraph(
    navController: NavHostController,
    startDestination: Destination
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
            Text(
                text = "MainScreenDestination ${Random(123).nextDouble()}"
            )
        }

    }
}