package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.data.repository.billing.MockBillingRepositoryImpl
import org.koin.dsl.module

private val repositoryModule = module {
    single<BillingRepository> {
        MockBillingRepositoryImpl()
    }
}

val flavorStoreModule = repositoryModule