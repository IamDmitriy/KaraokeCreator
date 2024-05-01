package com.easyapps.currencyConverter.di

import org.koin.core.module.Module

expect fun getPlatformModules(): List<Module>

// Common App Definitions
val appModules = uiModule +
        domainModule +
        dataModules +
        getPlatformModules()