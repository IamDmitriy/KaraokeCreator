package com.easyapps.currencyConverter.di

import android.content.Context
import android.content.SharedPreferences
import com.easyapps.currencyConverter.core.common.utils.StorageDirAndroidImpl
import com.easyapps.currencyConverter.core.common.utils.StorageDirProvider
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.GoogleBillingRDS
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.GoogleBillingRDSImpl
import com.easyapps.currencyConverter.data.repository.appVersion.AppVersionRepository
import com.easyapps.currencyConverter.data.repository.appVersion.AppVersionRepositoryAndroidImpl
import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.data.repository.billing.GoogleBillingRepositoryImpl
import com.easyapps.currencyConverter.ui.information.InformationViewModel
import com.easyapps.currencyConverter.ui.languageSettings.LanguageSettingsViewModel
import com.easyapps.currencyConverter.ui.main.MainViewModel
import com.easyapps.currencyConverter.ui.premium.PremiumScreenViewModel
import com.easyapps.currencyConverter.ui.rates2.RatesViewModel2
import com.easyapps.currencyConverter.ui.ratesSearchBar.RatesSearchBarViewModel
import com.easyapps.currencyConverter.ui.splash.SplashViewModel
import com.easyapps.currencyConverter.ui.testBilling.TestBillingViewModel
import com.easyapps.currencyConverter.ui.testYandexAds.TestYandexAdsViewModel
import com.easyapps.currencyConverter.ui.themeSettings.ThemeSettingsViewModel
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformViewModelModule: Module = module {
    viewModel {
        SplashViewModel(
            ratesRepository = get(),
            appRepository = get(),
            remoteSettingsRepository = get(),
            appOpenAdRepository = get()
        )
    }

    viewModel {
        MainViewModel(
            adsRepository = get(),
            appVersionRepository = get(),
            interstitialAdRepository = get()
        )
    }

    viewModel {
        ThemeSettingsViewModel(
            themeRepository = get(),
            premiumRepository = get()
        )
    }

    viewModel {
        LanguageSettingsViewModel(
            languageRepository = get()
        )
    }

    viewModel {
        InformationViewModel(
            remoteSettingsRepository = get()
        )
    }

    viewModel {
        RatesSearchBarViewModel(
            ratesRepository = get()
        )
    }

    viewModel {
        RatesViewModel2(
            ratesRepository = get()
        )
    }

    viewModel {
        TestYandexAdsViewModel(
            adsRepository = get()
        )
    }

    viewModel {
        PremiumScreenViewModel(
            billingRepository = get(),
            remoteSettingRepository = get(),
            conditionsCheckParamsProvider = get()
        )
    }

    viewModel {
        TestBillingViewModel(
            billingRepository = get()
        )
    }
}
actual val platformLocalDataSourceModule: Module = module {
    single<StorageDirProvider> {
        StorageDirAndroidImpl(
            context = androidContext()
        )
    }

    single<Settings> {
        val delegate: SharedPreferences =
            androidApplication()
                .getSharedPreferences("app_shared_prefs", Context.MODE_PRIVATE)
        val settings: Settings = SharedPreferencesSettings(delegate)
        settings
    }
}
actual val platformRepositoryModule: Module = module {
    single<AppVersionRepository> {
        AppVersionRepositoryAndroidImpl()
    }

    single<BillingRepository> {
        // MockBillingRepositoryImpl()

        GoogleBillingRepositoryImpl(
            googleBillingRDS = get()
        )
    }
}
actual val platformRemoteDataSourceModule: Module = module {
    single<GoogleBillingRDS> {
        GoogleBillingRDSImpl(
            application = androidApplication()
        )
    }
}