package com.easyapps.currencyConverter.ui.testYandexAds

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.viewinterop.AndroidView
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.ui.toPx
import com.easyapps.currencyConverter.model.ADS_DEBUG_TAG
import com.yandex.mobile.ads.banner.BannerAdEventListener
import com.yandex.mobile.ads.banner.BannerAdSize
import com.yandex.mobile.ads.banner.BannerAdView
import com.yandex.mobile.ads.common.AdRequest
import com.yandex.mobile.ads.common.AdRequestError
import com.yandex.mobile.ads.common.ImpressionData

@Composable
actual fun YandexInlineBanner(
    modifier: Modifier,
    adUnitId: String,
    inLazyList: Boolean // TODO про это у меня остался вопрос, как сделать это для списка
) {
    val density = LocalDensity.current
    var dpSize: DpSize? by remember {
        mutableStateOf(null)
    }

    LaunchedEffect(dpSize) {
        log("dpSize = $dpSize", ADS_DEBUG_TAG)
    }

    Box(
        modifier = modifier
            .onSizeChanged {
                dpSize = with(density) {
                    DpSize(
                        height = it.height.toDp(),
                        width = it.width.toDp()
                    )
                }
            }
    ) {
        val curDpSize = dpSize ?: return

        AndroidView(
            modifier = Modifier
                .fillMaxSize(),
            factory = { context ->
                BannerAdView(
                    context = context
                ).apply {
                    setAdUnitId(adUnitId)
                    setAdSize(
                        BannerAdSize.inlineSize(
                            context = context,
                            width = curDpSize
                                .width
                                .toPx(context = context)
                                .toInt(), // TODO как здесь взять ширину родителя, которую задали через modifier
                            maxHeight = curDpSize
                                .height
                                .toPx(context = context)
                                .toInt()
                        )
                    )
                    setBannerAdEventListener(
                        object : BannerAdEventListener {
                            override fun onAdClicked() {
                                log("$this onAdClicked", ADS_DEBUG_TAG)
                            }

                            override fun onAdFailedToLoad(error: AdRequestError) {
                                log("$this onAdFailedToLoad error = $error", ADS_DEBUG_TAG)
                            }

                            override fun onAdLoaded() {
                                log("$this onAdLoaded", ADS_DEBUG_TAG)
                            }

                            override fun onImpression(impressionData: ImpressionData?) {
                                log("$this onImpression = $impressionData", ADS_DEBUG_TAG)
                            }

                            override fun onLeftApplication() {
                                log("$this onLeftApplication", ADS_DEBUG_TAG)
                            }

                            override fun onReturnedToApplication() {
                                log("$this onReturnedToApplication", ADS_DEBUG_TAG)
                            }
                        }
                    )
                    loadAd(
                        adRequest = AdRequest.Builder().build()
                    )
                }
            },
            onReset = if (inLazyList) {
                { /*empty fun */ }
            } else null
        )
    }
}

@Composable
actual fun YandexStickyBanner(
    modifier: Modifier,
    adUnitId: String
) {
    var widthDp: Dp? by remember {
        mutableStateOf(value = null)
    }
    val density = LocalDensity.current

    Box(
        modifier = modifier
            .fillMaxWidth()
            .onSizeChanged {
                widthDp = with(density) {
                    it.width.toDp()
                }
            },
    ) {
        val w = widthDp ?: return

        AndroidView(
            modifier = Modifier
                .fillMaxWidth(),
            factory = { context ->
                BannerAdView(
                    context = context
                ).apply {
                    setAdUnitId(adUnitId)
                    setAdSize(
                        BannerAdSize.stickySize(
                            context = context,
                            width = w.toPx(context).toInt()
                        )
                    )
                    setBannerAdEventListener(
                        object : BannerAdEventListener {
                            override fun onAdClicked() {
                                log("$this onAdClicked", ADS_DEBUG_TAG)
                            }

                            override fun onAdFailedToLoad(error: AdRequestError) {
                                log("$this onAdFailedToLoad error = $error", ADS_DEBUG_TAG)
                            }

                            override fun onAdLoaded() {
                                log("$this onAdLoaded", ADS_DEBUG_TAG)
                            }

                            override fun onImpression(impressionData: ImpressionData?) {
                                log("$this onImpression = $impressionData", ADS_DEBUG_TAG)
                            }

                            override fun onLeftApplication() {
                                log("$this onLeftApplication", ADS_DEBUG_TAG)
                            }

                            override fun onReturnedToApplication() {
                                log("$this onReturnedToApplication", ADS_DEBUG_TAG)
                            }
                        }
                    )
                    loadAd(
                        adRequest = AdRequest.Builder().build()
                    )
                }
            }
        )
    }
}