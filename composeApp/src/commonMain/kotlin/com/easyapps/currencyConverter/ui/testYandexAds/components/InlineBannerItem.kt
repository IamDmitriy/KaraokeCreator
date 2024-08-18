package com.easyapps.currencyConverter.ui.testYandexAds.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.ui.list.BaseListCallback
import com.easyapps.currencyConverter.core.ui.list.BaseListItem
import com.easyapps.currencyConverter.ui.testYandexAds.YandexInlineBanner

class InlineBannerItem(
    override val itemId: Any,
    private val adUnitId: String
) : BaseListItem() {


    @Composable
    override fun Component(callback: BaseListCallback?, modifier: Modifier) {
        YandexInlineBanner(
            modifier = modifier
                .fillMaxWidth()
                .height(200.dp),
            adUnitId = adUnitId,
            inLazyList = true
        )
    }
}