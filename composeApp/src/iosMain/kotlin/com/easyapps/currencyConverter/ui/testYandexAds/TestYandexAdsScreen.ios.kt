package com.easyapps.currencyConverter.ui.testYandexAds

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun YandexInlineBanner(
    modifier: Modifier,
    adUnitId: String,
    inLazyList: Boolean
) {
    Text(
        modifier = modifier,
        text = "YandexInlineBanner iOS"
    )
}