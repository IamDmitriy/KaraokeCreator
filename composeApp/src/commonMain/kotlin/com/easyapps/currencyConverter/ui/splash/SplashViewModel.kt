package com.easyapps.currencyConverter.ui.splash

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class SplashViewModel : ViewModel(), SplashScreenListener {

    private val _eventsFlow: MutableSharedFlow<SplashScreenEvents> = MutableSharedFlow()
    val eventsFlow = _eventsFlow.asSharedFlow()

    override fun onAnimSuccess() {
        TODO("Not yet implemented")
    }

}