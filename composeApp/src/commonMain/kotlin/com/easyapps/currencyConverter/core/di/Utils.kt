package com.easyapps.currencyConverter.core.di

import org.koin.core.context.startKoin
import com.easyapps.currencyConverter.di.appModule

fun initKoin() {
    startKoin {
        modules(appModule)
    }
}