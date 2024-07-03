package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.core.common.utils.StorageDirProvider
import com.easyapps.currencyConverter.core.common.utils.StorageDirProviderIosImpl
import com.easyapps.currencyConverter.ui.splash.SplashViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual val platformViewModelModule: Module = module {
    singleOf(::SplashViewModel)
}
actual val platformLocalDataSourceModule: Module = module {
    single<StorageDirProvider> {
        StorageDirProviderIosImpl()
    }
}