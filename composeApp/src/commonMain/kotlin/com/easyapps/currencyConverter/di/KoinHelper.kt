package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.repository.language.LanguageRepository
import com.easyapps.currencyConverter.data.repository.language.LanguageRepositoryImpl
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import com.easyapps.currencyConverter.data.repository.rates.RatesRepositoryImpl
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

object KoinHelper : KoinComponent {

    fun getLanguageRepository(): LanguageRepository {
        val instance: LanguageRepository by inject<LanguageRepositoryImpl>()
        return instance
    }

    fun getThemeRepository(): ThemeRepository {
        val instance: ThemeRepository by inject<ThemeRepository>() // TODO
        return instance
    }

    fun getRatesRepository(): RatesRepository {
        val instance: RatesRepository by inject<RatesRepositoryImpl>()
        return instance
    }

}
