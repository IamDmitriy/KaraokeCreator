package com.easyapps.currencyConverter.di

import org.koin.dsl.module


val commonModule = module {
    single {
        TestSingleClass()
    }
}

class TestSingleClass(
    val x: Int = 1
)

val testModule = commonModule

// Common App Definitions
val appModule = testModule + uiModule + domainModule + dataModule