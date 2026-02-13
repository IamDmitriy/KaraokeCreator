package com.easyapps.currencyConverter.ui.mainActivity

import android.content.Intent
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.data.repository.language.LanguageRepository

class MainActivityViewModel(
    private val languageRepository: LanguageRepository,
) : BaseViewModel() {

    fun getLanguageCode(): String {
        return languageRepository.getCurLanguage().code
    }

    fun handleNewIntent(intent: Intent) {

    }

}