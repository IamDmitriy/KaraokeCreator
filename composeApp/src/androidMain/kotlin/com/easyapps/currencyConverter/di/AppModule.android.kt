package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.core.common.utils.StorageDirAndroidImpl
import com.easyapps.currencyConverter.core.common.utils.StorageDirProvider
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

private val commonModule = module {
    single<StorageDirProvider> {
        StorageDirAndroidImpl(
            context = androidContext()
        )
    }
}

private val androidAppModules: List<Module> = listOf(commonModule)

actual fun getPlatformModules(): List<Module> = androidAppModules