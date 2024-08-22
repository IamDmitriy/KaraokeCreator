package com.easyapps.currencyConverter.app

import android.app.Application
import android.content.res.Configuration
import com.easyapps.currencyConverter.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import java.util.Locale


fun initAndroidApp(
    isFirstOnCreate: Boolean,
    application: Application
) {
    startKoin {
        androidContext(application)
        modules(appModules)
    }

    initCommonApp(isFirstOnCreate = isFirstOnCreate)
}

fun setAppLocale(
    application: Application,
    languageCode: String
) {
    val locale = Locale(languageCode)
    Locale.setDefault(locale)
    val config = Configuration()
    config.setLocale(locale)
    application.createConfigurationContext(
        config
    )
}