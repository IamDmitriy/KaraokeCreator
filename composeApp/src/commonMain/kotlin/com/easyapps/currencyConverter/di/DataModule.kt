package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDS
import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDSImpl
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.RatesRDS
import com.easyapps.currencyConverter.data.remoteDataSource.ratesStorageImpl.RatesRDSStorageBuilder
import com.easyapps.currencyConverter.data.repository.language.LanguageRepository
import com.easyapps.currencyConverter.data.repository.language.LanguageRepositoryImpl
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import com.easyapps.currencyConverter.data.repository.rates.RatesRepositoryImpl
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepository
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepositoryImpl
import com.russhwolf.settings.Settings
import dev.gitlive.firebase.Firebase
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
}

private val localDataSourceModule = module {
    single<RatesLDS> {
        RatesLDSImpl(
            storageDirProvider = get()
        )
    }

    single {
        Settings()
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
        ThemeRepositoryImpl()
    }
}

val dataModules = localDataSourceModule +
        remoteDataSourceModule +
        repositoryModule +
        otherModule