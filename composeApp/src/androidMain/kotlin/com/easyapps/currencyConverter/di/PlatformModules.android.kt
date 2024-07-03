package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.core.common.utils.StorageDirAndroidImpl
import com.easyapps.currencyConverter.core.common.utils.StorageDirProvider
import com.easyapps.currencyConverter.ui.splash.SplashViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformViewModelModule: Module = module {
    viewModelOf(::SplashViewModel)
}
actual val platformLocalDataSourceModule: Module = module {
    single<StorageDirProvider> {
        StorageDirAndroidImpl(
            context = androidContext()
        )
    }
}