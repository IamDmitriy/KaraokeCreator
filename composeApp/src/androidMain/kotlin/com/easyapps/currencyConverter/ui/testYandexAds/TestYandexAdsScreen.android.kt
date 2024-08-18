package com.easyapps.currencyConverter.ui.testYandexAds

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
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
    maxHeightDp: Dp,
    widthDp: Dp,
    inLazyList: Boolean
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            BannerAdView(
                context = context
            ).apply {
                setAdUnitId(adUnitId)
                setAdSize(
                    BannerAdSize.inlineSize(
                        context = context,
                        width = widthDp
                            .toPx(context = context)
                            .toInt().apply {
                                log("widthDp = $widthDp widthDp = $widthDp", ADS_DEBUG_TAG)
                            }, // TODO как здесь взять ширину родителя, которую задали через modifier
                        maxHeight = maxHeightDp
                            .toPx(context = context)
                            .toInt().apply {
                                log("maxHeightDp = $maxHeightDp maxHeightPx = $this", ADS_DEBUG_TAG)
                            }
                    )
                )
                setBannerAdEventListener(
                    object : BannerAdEventListener {
                        override fun onAdClicked() {
                            log("onAdClicked", ADS_DEBUG_TAG)
                        }

                        override fun onAdFailedToLoad(error: AdRequestError) {
                            log("onAdFailedToLoad error = $error", ADS_DEBUG_TAG)
                        }

                        override fun onAdLoaded() {
                            log("onAdLoaded", ADS_DEBUG_TAG)
                        }

                        override fun onImpression(impressionData: ImpressionData?) {
                            log("onImpression = $impressionData", ADS_DEBUG_TAG)
                        }

                        override fun onLeftApplication() {
                            log("onLeftApplication", ADS_DEBUG_TAG)
                        }

                        override fun onReturnedToApplication() {
                            log("onReturnedToApplication", ADS_DEBUG_TAG)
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