package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.GoogleBillingRDS
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.GoogleBillingRDSImpl
import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.data.repository.billing.GoogleBillingRepositoryImpl
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module


private val repositoryModule = module {
    single<BillingRepository> {
        GoogleBillingRepositoryImpl(
            googleBillingRDS = get()
        )
    }
}

private val remoteDataSourceModule = module {
    single<GoogleBillingRDS> {
        GoogleBillingRDSImpl(
            application = androidApplication()
        )
    }
}

val flavorStoreModule = repositoryModule +
        remoteDataSourceModule