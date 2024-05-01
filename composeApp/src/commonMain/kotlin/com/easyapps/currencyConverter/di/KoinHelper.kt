package com.easyapps.currencyConverter.di

import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import com.easyapps.currencyConverter.data.repository.language.LanguageRepository
import com.easyapps.currencyConverter.data.repository.language.LanguageRepositoryImpl

object KoinHelper : KoinComponent {

    fun languageRepository(): LanguageRepository {
        val instance: LanguageRepository by inject<LanguageRepositoryImpl>()
        return instance
    }

}
