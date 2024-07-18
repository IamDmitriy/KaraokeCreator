package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.localDataSource.app.AppLDS
import com.easyapps.currencyConverter.data.localDataSource.app.AppLDSImpl
import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDS
import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDSImpl
import com.easyapps.currencyConverter.data.localDataSource.themeSettings.ThemeSettingsLDS
import com.easyapps.currencyConverter.data.localDataSource.themeSettings.ThemeSettingsLDSImpl
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.RatesRDS
import com.easyapps.currencyConverter.data.remoteDataSource.ratesStorageImpl.RatesRDSStorageBuilder
import com.easyapps.currencyConverter.data.remoteDataSource.remoteSettings.RemoteSettingsRDS
import com.easyapps.currencyConverter.data.remoteDataSource.remoteSettings.RemoteSettingsRDSImpl
import com.easyapps.currencyConverter.data.repository.app.AppRepository
import com.easyapps.currencyConverter.data.repository.app.AppRepositoryImpl
import com.easyapps.currencyConverter.data.repository.language.LanguageRepository
import com.easyapps.currencyConverter.data.repository.language.LanguageRepositoryImpl
import com.easyapps.currencyConverter.data.repository.premium.PremiumRepository
import com.easyapps.currencyConverter.data.repository.premium.PremiumRepositoryImpl
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import com.easyapps.currencyConverter.data.repository.rates.RatesRepositoryImpl
import com.easyapps.currencyConverter.data.repository.remoteSettings.RemoteSettingsRepository
import com.easyapps.currencyConverter.data.repository.remoteSettings.RemoteSettingsRepositoryImpl
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepository
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepositoryImpl
import com.russhwolf.settings.Settings
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.firestore
import dev.gitlive.firebase.remoteconfig.FirebaseRemoteConfig
import dev.gitlive.firebase.remoteconfig.remoteConfig
import dev.gitlive.firebase.storage.FirebaseStorage
import dev.gitlive.firebase.storage.storage
import org.koin.core.module.dsl.singleOf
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

    singleOf<Settings>(::Settings)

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
}

private val remoteDataSourceModule = module {
    single<RatesRDS> {
        RatesRDSStorageBuilder().build(
            firebaseStorage = get()
        )
    }

    single<RemoteSettingsRDS> {
        RemoteSettingsRDSImpl(
            firestore = get()
        )
    }
}

private val repositoryModule = module {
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

    single<ThemeRepository> {
        ThemeRepositoryImpl(
            premiumRepository = get(),
            lds = get()
        )
    }

    single<AppRepository> {
        AppRepositoryImpl(
            appLDS = get()
        )
    }

    single<PremiumRepository> {
        PremiumRepositoryImpl()
    }

    single<RemoteSettingsRepository> {
        RemoteSettingsRepositoryImpl(
            rds = get()
        )
    }
}

val dataModules = localDataSourceModule +
        remoteDataSourceModule +
        repositoryModule +
        otherModule