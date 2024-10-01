package com.easyapps.currencyConverter.di

import android.app.Application
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

object AndroidKoinHelper : KoinComponent {

    fun getApplication(): Application {
        val app: Application by inject()
        return app
    }

}