package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.repository.app.AppRepository
import com.easyapps.currencyConverter.data.repository.language.LanguageRepository
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import com.easyapps.currencyConverter.data.repository.theme.ThemeRepository
import com.russhwolf.settings.Settings
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

object KoinHelper : KoinComponent {

    fun getLanguageRepository(): LanguageRepository {
        val instance: LanguageRepository by inject()
        return instance
    }

    fun getThemeRepository(): ThemeRepository {
        val instance: ThemeRepository by inject()
        return instance
    }

    fun getRatesRepository(): RatesRepository {
        val instance: RatesRepository by inject()
        return instance
    }

    fun getSettings(): Settings {
        val instance: Settings by inject()
        return instance
    }

    fun getAppRepository(): AppRepository {
        val instance: AppRepository by inject()
        return instance
    }

}
