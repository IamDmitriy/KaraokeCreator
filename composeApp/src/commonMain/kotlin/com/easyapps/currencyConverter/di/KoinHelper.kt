package com.easyapps.currencyConverter.di

import com.easyapps.currencyConverter.data.repository.ads.AdsRepository
import com.easyapps.currencyConverter.data.repository.app.AppRepository
import com.easyapps.currencyConverter.data.repository.appOpenAdd.AppOpenAdRepository
import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.data.repository.interstitialAd.InterstitialAdRepository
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

    fun getAdsRepository(): AdsRepository {
        val instance: AdsRepository by inject()
        return instance
    }

    fun getAppOpenAdRepository(): AppOpenAdRepository {
        val instance: AppOpenAdRepository by inject()
        return instance
    }

    fun getInterstitialAdRepository(): InterstitialAdRepository {
        val instance: InterstitialAdRepository by inject()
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

    fun getBillingRepository(): BillingRepository {
        val instance: BillingRepository by inject()
        return instance
    }

}
