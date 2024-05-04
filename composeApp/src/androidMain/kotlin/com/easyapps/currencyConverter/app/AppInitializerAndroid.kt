package com.easyapps.currencyConverter.app

import android.app.Application
import com.easyapps.currencyConverter.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

fun initAndroidApp(application: Application) {
    startKoin {
        androidContext(application)
        modules(appModules)
    }
    initApp()
}