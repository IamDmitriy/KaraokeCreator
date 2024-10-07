package com.easyapps.currencyConverter.ui.mainActivity

import App
import android.content.Intent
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
import com.easyapps.currencyConverter.model.APP_OPEN_AD_DEBUG_TAG
import com.easyapps.currencyConverter.model.INTERSTITIAL_AD_DEBUG_TAG
import com.yandex.mobile.ads.appopenad.AppOpenAdEventListener
import com.yandex.mobile.ads.common.AdError
import com.yandex.mobile.ads.common.ImpressionData
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import java.util.Locale

class MainActivity : ComponentActivity() {

    private var processLifecycleObserverWasInit = false

    private val viewModel: MainActivityViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        // TODO вынести в инит прилы андроида?
        val code = viewModel.getLanguageCode()
        if (Locale.getDefault().language.equals(other = code, ignoreCase = true)) {
            Locale.setDefault(Locale(code))
        }

        super.onCreate(savedInstanceState)

        setContent { App() }

        // Можно в биллин репо передать чтобы закрыть конкретику в активити
        if (savedInstanceState == null) {
            viewModel.handleNewIntent(intent = intent)
        }

        observeInterstitialAdEvents()

        observeOpenAppAdEvents()

        observeBillingEvents()

        initAppObserver()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        viewModel.handleNewIntent(intent = intent)
    }

    private fun initAppObserver() {
        if (processLifecycleObserverWasInit) return
        processLifecycleObserverWasInit = true

        ProcessLifecycleOwner.get().lifecycle.addObserver(
            object : DefaultLifecycleObserver {
                override fun onStart(owner: LifecycleOwner) {
                    super.onResume(owner)
                    log("ProcessLifecycleOwner 2 onStart", APP_OPEN_AD_DEBUG_TAG)
                    viewModel.appOpenAdRepository.onAppCameFromBackground()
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
                viewModel.androidBillingRepository.billingEventFlow.collect { billingEvent ->
                    billingEvent.launchBilling(activity = this@MainActivity)
                }
            }
        }
    }

}