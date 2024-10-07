package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.core.common.utils.StorageDirProvider
import com.easyapps.currencyConverter.core.common.utils.StorageDirProviderIosImpl
import com.easyapps.currencyConverter.data.repository.appVersion.AppVersionRepository
import com.easyapps.currencyConverter.data.repository.appVersion.AppVersionRepositoryIOSImpl
import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.data.repository.billing.MockIosBillingRepositoryImpl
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
import com.russhwolf.settings.NSUserDefaultsSettings
import com.russhwolf.settings.Settings
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSUserDefaults

actual val platformViewModelModule: Module = module {
    single {
        SplashViewModel(
            ratesRepository = get(),
            appRepository = get(),
            remoteSettingsRepository = get(),
            appOpenAdRepository = get()
        )
    }

    single {
        MainViewModel(
            appVersionRepository = get(),
            adsRepository = get(),
            interstitialAdRepository = get()
        )
    }

    single {
        ThemeSettingsViewModel(
            themeRepository = get(),
            premiumRepository = get()
        )
    }

    single {
        LanguageSettingsViewModel(
            languageRepository = get()
        )
    }

    single {
        InformationViewModel(
            remoteSettingsRepository = get()
        )
    }

    single {
        RatesSearchBarViewModel(
            ratesRepository = get()
        )
    }

    single {
        RatesViewModel2(
            ratesRepository = get()
        )
    }

    single {
        TestYandexAdsViewModel(
            adsRepository = get()
        )
    }

    single {
        PremiumScreenViewModel(
            billingRepository = get(),
            remoteSettingRepository = get(),
            conditionsCheckParamsProvider = get()
        )
    }

    single {
        TestBillingViewModel(
            billingRepository = get()
        )
    }
}
actual val platformLocalDataSourceModule: Module = module {
    single<StorageDirProvider> {
        StorageDirProviderIosImpl()
    }

    single<Settings> {
        val delegate: NSUserDefaults = NSUserDefaults.standardUserDefaults
        val settings: Settings = NSUserDefaultsSettings(delegate)
        settings
    }
}

actual val platformRepositoryModule: Module = module {
    single<AppVersionRepository> {
        AppVersionRepositoryIOSImpl()
    }

    single<BillingRepository> {
        MockIosBillingRepositoryImpl()
    }
}
actual val platformRemoteDataSourceModule: Module = module {

}

actual val platformFlavorModule: Module = module {

}