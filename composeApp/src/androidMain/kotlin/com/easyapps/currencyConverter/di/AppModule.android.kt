package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.core.common.utils.StorageDirAndroidImpl
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.Module
import org.koin.dsl.module

private val commonModule = module {
    single {
        StorageDirAndroidImpl(
            application = androidApplication()
        )
    }
}

private val androidAppModules: List<Module> = listOf(commonModule)

actual fun getPlatformModules(): List<Module> = androidAppModules