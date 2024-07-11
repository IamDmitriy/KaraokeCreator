package com.easyapps.currencyConverter.ui.main

sealed interface MainScreenEvent {

    data class OnNavigate(
        val route: String
    ) : MainScreenEvent

    data class ShareText(
        val text: String
    ) : MainScreenEvent

}