package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.BuildConfig
import com.easyapps.currencyConverter.R
import com.easyapps.currencyConverter.core.common.isDebug
import com.easyapps.currencyConverter.data.repository.BillingClientThemeProviderImpl
import com.easyapps.currencyConverter.data.repository.RuStoreExternalPaymentLoggerFactoryImpl
import com.easyapps.currencyConverter.data.repository.billing.AndroidBillingRepository
import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.data.repository.billing.MockAndroidBillingRepositoryImpl
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module
import ru.rustore.sdk.billingclient.RuStoreBillingClient
import ru.rustore.sdk.billingclient.RuStoreBillingClientFactory
import ru.rustore.sdk.billingclient.provider.BillingClientThemeProvider

private val otherModule = module {
    single<BillingClientThemeProvider> {
        BillingClientThemeProviderImpl(
            themeRepository = get()
        )
    }

    single<RuStoreBillingClient> {
        val application = androidApplication()

        RuStoreBillingClientFactory.create(
            context = application,
            consoleApplicationId = BuildConfig.RU_STORE_APP_ID,
            deeplinkScheme = application.getString(R.string.app_scheme),
            themeProvider = get(),
            externalPaymentLoggerFactory = if (!isDebug()) {
                null
            } else {
                RuStoreExternalPaymentLoggerFactoryImpl()
            },
            debugLogs = isDebug()
        )
    }
}

private val repositoryModule = module {
    single<BillingRepository> {
        get<AndroidBillingRepository>()
    }

    single<AndroidBillingRepository> {
        MockAndroidBillingRepositoryImpl()
    }
}

val flavorStoreModule = otherModule + repositoryModule