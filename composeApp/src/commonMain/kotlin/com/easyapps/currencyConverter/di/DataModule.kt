package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDSImpl
import com.easyapps.currencyConverter.data.remoteDataSource.ratesStorageImpl.RatesRDSStorageBuilder
import com.easyapps.currencyConverter.data.repository.language.LanguageRepositoryImpl
import com.easyapps.currencyConverter.data.repository.rates.RatesRepositoryImpl
import com.russhwolf.settings.Settings
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.remoteconfig.remoteConfig
import dev.gitlive.firebase.storage.FirebaseStorage
import dev.gitlive.firebase.storage.storage
import org.koin.dsl.module

private val otherModule = module {
    single<FirebaseStorage> {
        Firebase.storage
    }

    single {
        Firebase.remoteConfig
    }
}

private val localDataSourceModule = module {
    single {
        RatesLDSImpl(
            storageDirProvider = get()
        )
    }

    single {
        Settings()
    }
}

private val remoteDataSourceModule = module {
    single {
        RatesRDSStorageBuilder().build(
            firebaseStorage = get()
        )
    }
}

private val repositoryModule = module {
    single {
        RatesRepositoryImpl(
            ratesLDS = get<RatesLDSImpl>(),
            ratesRDS = get()
        )
    }

    single {
        LanguageRepositoryImpl(
            settings = get()
        )
    }
}

val dataModules = localDataSourceModule +
        remoteDataSourceModule +
        repositoryModule +
        otherModule