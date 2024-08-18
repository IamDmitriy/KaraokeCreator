package com.easyapps.currencyConverter.ui.testYandexAds

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
actual fun YandexInlineBanner(
    modifier: Modifier,
    adUnitId: String,
    maxHeightDp: Dp,
    widthDp: Dp,
    inLazyList: Boolean
) {
    Text(
        modifier = modifier,
        text = "YandexInlineBanner iOS"
    )
}