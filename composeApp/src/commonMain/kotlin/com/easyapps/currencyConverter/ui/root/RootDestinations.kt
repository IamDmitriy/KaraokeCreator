package com.easyapps.currencyConverter.ui.root

import com.easyapps.currencyConverter.core.ui.navigation.Destination

data object SplashScreenDestination : Destination {
    override val route: String = "splash_screen"
}


data object MainScreenDestination : Destination {
    override val route: String = "main_screen"
}