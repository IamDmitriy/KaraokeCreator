package com.easyapps.currencyConverter.ui.mainActivity

import android.content.Intent
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.data.repository.ads.AdsRepository
import com.easyapps.currencyConverter.data.repository.appOpenAdd.AppOpenAdRepository
import com.easyapps.currencyConverter.data.repository.billing.AndroidBillingRepository
import com.easyapps.currencyConverter.data.repository.interstitialAd.InterstitialAdRepository
import com.easyapps.currencyConverter.data.repository.language.LanguageRepository

class MainActivityViewModel(
    adsRepository: AdsRepository,
    val appOpenAdRepository: AppOpenAdRepository,
    val interstitialAdRepository: InterstitialAdRepository,
    val androidBillingRepository: AndroidBillingRepository,
    private val languageRepository: LanguageRepository,
) : BaseViewModel() {

    init {
        adsRepository.touch()
    }

    fun getLanguageCode(): String {
        return languageRepository.getCurLanguage().code
    }

    fun handleNewIntent(intent: Intent) {
        androidBillingRepository.onNewIntent(intent)
    }

}