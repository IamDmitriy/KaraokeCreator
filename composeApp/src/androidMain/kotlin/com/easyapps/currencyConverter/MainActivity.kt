package com.easyapps.currencyConverter

import App
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.di.KoinHelper
import com.easyapps.currencyConverter.model.ADS_DEBUG_TAG
import com.yandex.mobile.ads.common.AdError
import com.yandex.mobile.ads.common.ImpressionData
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener
import kotlinx.coroutines.launch
import java.util.Locale

class MainActivity : ComponentActivity() {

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

        lifecycleScope.launch {
            repeatOnLifecycle(
                state = Lifecycle.State.RESUMED
            ) {
                adsRepository.showInterstitialEvent.collect {
                    val interstitialAd = adsRepository.getInterstitialAd()?.interstitialAd
                        ?: return@collect

                    interstitialAd.setAdEventListener(
                        object : InterstitialAdEventListener {
                            override fun onAdClicked() {
                                log("onAdClicked", ADS_DEBUG_TAG)
                            }

                            override fun onAdDismissed() {
                                log("onAdDismissed", ADS_DEBUG_TAG)
                                adsRepository.clearAndReloadInterstitialAd()
                            }

                            override fun onAdFailedToShow(adError: AdError) {
                                log("adError = $adError", ADS_DEBUG_TAG)
                                adsRepository.clearAndReloadInterstitialAd()
                            }

                            override fun onAdImpression(impressionData: ImpressionData?) {
                                log("onAdImpression = $impressionData", ADS_DEBUG_TAG)
                            }

                            override fun onAdShown() {
                                log("onAdShown", ADS_DEBUG_TAG)
                            }
                        }
                    )

                    interstitialAd.show(this@MainActivity)
                }
            }
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}