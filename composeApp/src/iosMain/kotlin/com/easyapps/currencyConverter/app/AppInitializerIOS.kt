package com.easyapps.currencyConverter.app

import com.easyapps.currencyConverter.di.appModules
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.crashlytics.crashlytics
import dev.gitlive.firebase.initialize
import org.koin.core.context.startKoin

fun initAppIOS() {
    startKoin {
        modules(appModules)
    }

    Firebase.initialize()
    Firebase.crashlytics.setCrashlyticsCollectionEnabled(true)

    // TODO check it
    initCommonApp(isFirstOnCreate = true)
}