package com.easyapps.currencyConverter.di

import org.koin.dsl.module
import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDSImpl
import com.easyapps.currencyConverter.data.remoteDataSource.rates.builder.RatesRDSBuilder
import com.easyapps.currencyConverter.data.repository.language.LanguageRepositoryImpl
import com.easyapps.currencyConverter.data.repository.rates.RatesRepositoryImpl

private val localDataSourceModule = module {
    single {
        RatesLDSImpl()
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

val dataModule = localDataSourceModule + remoteDataSourceModule + repositoryModule