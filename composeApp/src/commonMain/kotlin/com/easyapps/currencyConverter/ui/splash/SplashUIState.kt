package com.easyapps.currencyConverter.ui.splash

data class SplashUIState(
    val isLabelVisible: Boolean,
    val isCircleRotated: Boolean,
) {
    companion object {
        val default = SplashUIState(
            isLabelVisible = false,
            isCircleRotated = false
        )
    }

}
