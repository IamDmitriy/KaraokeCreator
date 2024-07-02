package com.easyapps.currencyConverter.ui.splash

data class SplashUIState(
    val isLoading: Boolean
) {
    companion object {
        val default = SplashUIState(
            isLoading = false
        )
    }

}
