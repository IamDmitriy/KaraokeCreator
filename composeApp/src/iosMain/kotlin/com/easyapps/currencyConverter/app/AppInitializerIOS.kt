package com.easyapps.currencyConverter.app

import com.easyapps.currencyConverter.di.appModules
import org.koin.core.context.startKoin

fun initAppIOS() {
    startKoin {
        modules(appModules)
    }

    //Firebase.initialize()
    //Firebase.crashlytics.setCrashlyticsCollectionEnabled(true)

    initApp()
}