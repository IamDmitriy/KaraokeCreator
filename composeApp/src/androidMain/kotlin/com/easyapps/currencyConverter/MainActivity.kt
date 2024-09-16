package com.easyapps.currencyConverter

import App
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.di.KoinHelper
import com.easyapps.currencyConverter.model.APP_OPEN_AD_DEBUG_TAG
import com.easyapps.currencyConverter.model.INTERSTITIAL_AD_DEBUG_TAG
import com.yandex.mobile.ads.appopenad.AppOpenAdEventListener
import com.yandex.mobile.ads.common.AdError
import com.yandex.mobile.ads.common.ImpressionData
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener
import kotlinx.coroutines.launch
import java.util.Locale

class MainActivity : ComponentActivity() {

    private val appOpenAdRepository by lazy {
        KoinHelper.getAppOpenAdRepository()
    }
    private val interstitialAdRepository by lazy {
        KoinHelper.getInterstitialAdRepository()
    }

    private val openAppAdRepository
        get() = KoinHelper.getAppOpenAdRepository()

    private val billingRepository
        get() = KoinHelper.getBillingRepository()

    private var processLifecycleObserverWasInit = false

    override fun onCreate(savedInstanceState: Bundle?) {
        // TODO вынести в инит прилы андроида?
        val code = KoinHelper.getLanguageRepository().getCurLanguage().code
        if (Locale.getDefault().language.equals(other = code, ignoreCase = true)) {
            Locale.setDefault(Locale(code))
        }

        val adsRepository = KoinHelper.getAdsRepository()
        adsRepository.touch()

        super.onCreate(savedInstanceState)

        setContent {
            App()
        }

        observeInterstitialAdEvents()

        observeOpenAppAdEvents()

        observeBillingEvents()

        initAppObserver()
    }

    private fun initAppObserver() {
        if (processLifecycleObserverWasInit) return
        processLifecycleObserverWasInit = true

        ProcessLifecycleOwner.get().lifecycle.addObserver(
            object : DefaultLifecycleObserver {
                override fun onStart(owner: LifecycleOwner) {
                    super.onResume(owner)
                    log("ProcessLifecycleOwner 2 onStart", APP_OPEN_AD_DEBUG_TAG)
                    openAppAdRepository.onAppCameFromBackground()
                }

                override fun onCreate(owner: LifecycleOwner) {
                    super.onCreate(owner)
                    log("ProcessLifecycleOwner 2 onCreate", APP_OPEN_AD_DEBUG_TAG)
                }

                override fun onPause(owner: LifecycleOwner) {
                    super.onPause(owner)
                    log("ProcessLifecycleOwner 2 onPause", APP_OPEN_AD_DEBUG_TAG)
                }
            }
        )
    }

    private fun observeOpenAppAdEvents() {
        lifecycleScope.launch {
            repeatOnLifecycle(state = Lifecycle.State.CREATED) {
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
                        it.show(this@MainActivity)
                    }
                }
            }
        }
    }

    private fun observeInterstitialAdEvents() {
        lifecycleScope.launch {
            repeatOnLifecycle(
                state = Lifecycle.State.RESUMED
            ) {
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

                    interstitialAd.show(this@MainActivity)
                }
            }
        }
    }

    private fun observeBillingEvents() {
        lifecycleScope.launch {
            repeatOnLifecycle(
                state = Lifecycle.State.RESUMED
            ) {
                billingRepository.billingEventFlow.collect { billingEvent ->
                    billingEvent.launchBilling(activity = this@MainActivity)
                }
            }
        }
    }

}