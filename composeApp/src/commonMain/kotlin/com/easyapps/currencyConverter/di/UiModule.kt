package com.easyapps.currencyConverter.di

import org.koin.dsl.module
import com.easyapps.currencyConverter.data.repository.rates.RatesRepositoryImpl
import com.easyapps.currencyConverter.ui.rates.RatesViewModel
import com.easyapps.currencyConverter.ui.test.TestViewModel

val uiModule = module {
    single {
        TestViewModel()
    }

    single {
        RatesViewModel(
            ratesRepository = get<RatesRepositoryImpl>()
        )
    }
}