package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.core.common.utils.StorageDirProvider
import com.easyapps.currencyConverter.core.common.utils.StorageDirProviderIosImpl
import org.koin.core.module.Module
import org.koin.dsl.module

private val commonModule = module {
    single<StorageDirProvider> {
        StorageDirProviderIosImpl()
    }
}

private val iosAppModules = listOf(commonModule)

actual fun getPlatformModules(): List<Module> = iosAppModules