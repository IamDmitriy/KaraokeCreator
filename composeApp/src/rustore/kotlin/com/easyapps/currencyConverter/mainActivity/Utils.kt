package com.easyapps.currencyConverter.mainActivity

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.APP_OPEN_AD_DEBUG_TAG
import com.easyapps.currencyConverter.model.INTERSTITIAL_AD_DEBUG_TAG
import com.easyapps.currencyConverter.ui.mainActivity.MainActivity
import com.easyapps.currencyConverter.ui.mainActivity.MainActivityViewModel
import com.yandex.mobile.ads.appopenad.AppOpenAdEventListener
import com.yandex.mobile.ads.common.AdError
import com.yandex.mobile.ads.common.ImpressionData
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener
import kotlinx.coroutines.launch

fun observeOpenAppAdEvents(
    viewModel: MainActivityViewModel,
    mainActivity: MainActivity
) {
    mainActivity.lifecycleScope.launch {
        mainActivity.repeatOnLifecycle(state = Lifecycle.State.CREATED) {

            val appOpenAdRepository = viewModel.appOpenAdRepository
            appOpenAdRepository.showAddEvent.collect {
                appOpenAdRepository.getAd()?.appOpenAd?.let {
                    it.setAdEventListener(
                        appOpenAdEventListener = object : AppOpenAdEventListener {
                            override fun onAdShown() {
                                // Called when ad is shown.
                            }

                            override fun onAdFailedToShow(adError: AdError) {
                                // Called when ad failed to show.
                            }

                            override fun onAdDismissed() {
                                // Called when ad is dismissed.
                                // Clean resources after dismiss and preload new ad.
                                appOpenAdRepository.clearAndReload()
                            }

                            override fun onAdClicked() {
                                // Called when a click is recorded for an ad.
                            }

                            override fun onAdImpression(impressionData: ImpressionData?) {
                                // Called when an impression is recorded for an ad.
                                // Get Impression Level Revenue Data in argument.
                            }
                        }
                    )
                    log("appOpenAdRepository.showAddEvent.collect", APP_OPEN_AD_DEBUG_TAG)
                    it.show(mainActivity)
                }
            }
        }
    }
}

fun observeInterstitialAdEvents(
    viewModel: MainActivityViewModel,
    mainActivity: MainActivity
) {
    mainActivity.lifecycleScope.launch {
        mainActivity.repeatOnLifecycle(
            state = Lifecycle.State.RESUMED
        ) {
            val interstitialAdRepository = viewModel.interstitialAdRepository
            interstitialAdRepository.showInterstitialEvent.collect {
                val interstitialAd = interstitialAdRepository
                    .getInterstitialAd()
                    ?.interstitialAd
                    ?: return@collect

                interstitialAd.setAdEventListener(
                    object : InterstitialAdEventListener {
                        override fun onAdClicked() {
                            log("onAdClicked", INTERSTITIAL_AD_DEBUG_TAG)
                        }

                        override fun onAdDismissed() {
                            log("onAdDismissed", INTERSTITIAL_AD_DEBUG_TAG)
                            interstitialAdRepository.clearAndReloadInterstitialAd()
                        }

                        override fun onAdFailedToShow(adError: AdError) {
                            log("adError = $adError", INTERSTITIAL_AD_DEBUG_TAG)
                            interstitialAdRepository.clearAndReloadInterstitialAd()
                        }

                        override fun onAdImpression(impressionData: ImpressionData?) {
                            log("onAdImpression = $impressionData", INTERSTITIAL_AD_DEBUG_TAG)
                        }

                        override fun onAdShown() {
                            log("onAdShown", INTERSTITIAL_AD_DEBUG_TAG)
                        }
                    }
                )

                interstitialAd.show(mainActivity)
            }
        }
    }
}

fun observeBillingEvents(
    viewModel: MainActivityViewModel,
    mainActivity: MainActivity
) {
    mainActivity.lifecycleScope.launch {
        mainActivity.repeatOnLifecycle(
            state = Lifecycle.State.RESUMED
        ) {
            viewModel.androidBillingRepository.billingEventFlow.collect { billingEvent ->
                billingEvent.launchBilling(activity = mainActivity)
            }
        }
    }
}