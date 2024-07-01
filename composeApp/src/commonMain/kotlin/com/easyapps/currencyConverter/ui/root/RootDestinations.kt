package com.easyapps.currencyConverter.ui.root

import com.easyapps.currencyConverter.core.ui.navigation.Destination
import kotlinx.serialization.Serializable

@Serializable
data object SplashScreenDestination : Destination {
    override val route: String = "splash_screen"
}

@Serializable
data object MainScreenDestination : Destination {
    override val route: String = "main_screen"
}