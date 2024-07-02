package com.easyapps.currencyConverter.ui.splash

interface SplashScreenListener {

    companion object {
        val default = object : SplashScreenListener {
            override fun onAnimSuccess() = Unit
        }
    }

    fun onAnimSuccess()

}