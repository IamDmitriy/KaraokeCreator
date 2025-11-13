package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.repository.billing.AndroidBillingRepository
import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.data.repository.billing.MockAndroidBillingRepositoryImpl
import org.koin.dsl.module

private val repositoryModule = module {
    single<BillingRepository> {
        get<AndroidBillingRepository>()
    }

    single<AndroidBillingRepository> {
        MockAndroidBillingRepositoryImpl()
    }
}

val flavorStoreModule = repositoryModule

