package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.repository.language.LanguageRepositoryImpl
import com.easyapps.currencyConverter.data.repository.rates.RatesRepositoryImpl
import com.easyapps.currencyConverter.ui.languageSettings.LanguageSettingsViewModel
import com.easyapps.currencyConverter.ui.rates.RatesViewModel
import com.easyapps.currencyConverter.ui.test.TestViewModel
import org.koin.dsl.module

val uiModule = module {
    single {
        TestViewModel()
    }

    single {
        RatesViewModel(
            ratesRepository = get<RatesRepositoryImpl>()
        )
    }

    single {
        LanguageSettingsViewModel(
            languageRepository = get<LanguageRepositoryImpl>()
        )
    }
}