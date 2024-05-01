package com.easyapps.currencyConverter.core.di

import com.easyapps.currencyConverter.di.appModules
import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(appModules)
    }
}