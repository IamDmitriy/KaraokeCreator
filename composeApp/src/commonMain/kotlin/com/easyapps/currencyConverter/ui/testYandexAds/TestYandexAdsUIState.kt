package com.easyapps.currencyConverter.ui.testYandexAds

import com.easyapps.currencyConverter.core.ui.list.BaseListItem


data class TestYandexAdsUIState(
    val isAdsAvailable: Boolean,
    val items: List<BaseListItem>
)