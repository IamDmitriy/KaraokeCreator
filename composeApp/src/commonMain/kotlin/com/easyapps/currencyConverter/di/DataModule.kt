package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDSImpl
import com.easyapps.currencyConverter.data.remoteDataSource.rates.builder.RatesRDSBuilder
import com.easyapps.currencyConverter.data.repository.language.LanguageRepositoryImpl
import com.easyapps.currencyConverter.data.repository.rates.RatesRepositoryImpl
import org.koin.dsl.module

private val localDataSourceModule = module {
    single {
        RatesLDSImpl(
            storageDirProvider = get()
        )
    }
}

private val remoteDataSourceModule = module {
    single {
        RatesRDSBuilder().build()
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
        LanguageRepositoryImpl()
    }
}

val dataModules = localDataSourceModule + remoteDataSourceModule + repositoryModule