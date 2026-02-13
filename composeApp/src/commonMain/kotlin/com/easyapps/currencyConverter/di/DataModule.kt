package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.core.common.conditions.conditions.ConditionsCheckParamsProvider
import com.easyapps.currencyConverter.data.localDataSource.ads.AdsLDS
import com.easyapps.currencyConverter.data.localDataSource.ads.AdsLDSImpl
import com.easyapps.currencyConverter.data.localDataSource.app.AppLDS
import com.easyapps.currencyConverter.data.localDataSource.app.AppLDSImpl
import com.easyapps.currencyConverter.data.localDataSource.premium.PremiumLDS
import com.easyapps.currencyConverter.data.localDataSource.premium.PremiumLDSImpl
import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDS
import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDSImpl
import com.easyapps.currencyConverter.data.localDataSource.themeSettings.ThemeSettingsLDS
import com.easyapps.currencyConverter.data.localDataSource.themeSettings.ThemeSettingsLDSImpl
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.RatesRDS
import com.easyapps.currencyConverter.data.remoteDataSource.ratesStorageImpl.RatesRDSStorageBuilder
import com.easyapps.currencyConverter.data.repository.app.AppRepository
import com.easyapps.currencyConverter.data.repository.app.AppRepositoryImpl
import com.easyapps.currencyConverter.data.repository.language.LanguageRepository
import com.easyapps.currencyConverter.data.repository.language.LanguageRepositoryImpl
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import com.easyapps.currencyConverter.data.repository.rates.RatesRepositoryImpl
import com.easyapps.currencyConverter.data.repository.remoteSettings.RemoteSettingsRepository
import com.easyapps.currencyConverter.data.repository.remoteSettings.RemoteSettingsRepositoryImpl
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepository
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepositoryImpl
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.firestore
import dev.gitlive.firebase.remoteconfig.FirebaseRemoteConfig
import dev.gitlive.firebase.remoteconfig.remoteConfig
import dev.gitlive.firebase.storage.FirebaseStorage
import dev.gitlive.firebase.storage.storage
import org.koin.dsl.module

private val otherModule = module {
    single<FirebaseStorage> {
        Firebase.storage
    }

    single<FirebaseRemoteConfig> {
        Firebase.remoteConfig
    }

    single<FirebaseFirestore> {
        Firebase.firestore
    }
}

private val localDataSourceModule = module {
    single<RatesLDS> {
        RatesLDSImpl(
            storageDirProvider = get()
        )
    }

    single<AppLDS> {
        AppLDSImpl(
            settings = get()
        )
    }

    single<ThemeSettingsLDS> {
        ThemeSettingsLDSImpl(
            settings = get()
        )
    }

    single<AdsLDS> {
        AdsLDSImpl(
            settings = get()
        )
    }

    single<PremiumLDS> {
        PremiumLDSImpl(
            settings = get()
        )
    }
}

private val remoteDataSourceModule = module {
    single<RatesRDS> {
        RatesRDSStorageBuilder().build(
            firebaseStorage = get()
        )
    }

}

private val repositoryModule = module {

    single<ThemeRepository> {
        ThemeRepositoryImpl(
            lds = get()
        )
    }

    single<RatesRepository> {
        RatesRepositoryImpl(
            ratesLDS = get(),
            ratesRDS = get()
        )
    }

    single<LanguageRepository> {
        LanguageRepositoryImpl(
            settings = get()
        )
    }

    single<AppRepository> {
        AppRepositoryImpl(
            appLDS = get()
        )
    }

    single<RemoteSettingsRepository> {
        RemoteSettingsRepositoryImpl(
            firestore = get()
        )
    }

    single {
        ConditionsCheckParamsProvider(
            appVersionRepository = get()
        )
    }
}

val dataModules = localDataSourceModule +
        remoteDataSourceModule +
        repositoryModule +
        otherModule