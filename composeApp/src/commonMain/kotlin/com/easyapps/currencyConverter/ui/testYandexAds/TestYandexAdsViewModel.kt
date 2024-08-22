package com.easyapps.currencyConverter.ui.testYandexAds

import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.core.ui.list.BaseListItem
import com.easyapps.currencyConverter.data.repository.ads.AdsConstants
import com.easyapps.currencyConverter.data.repository.ads.AdsRepository
import com.easyapps.currencyConverter.ui.testYandexAds.components.InlineBannerItem
import com.easyapps.currencyConverter.ui.testYandexAds.components.TestAdsItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class TestYandexAdsViewModel(
    private val adsRepository: AdsRepository
) : BaseViewModel() {

    private val list = createList()

    val uiStateFlow = adsRepository.isAvailableFlow.map {
        TestYandexAdsUIState(
            isAdsAvailable = it == true,
            items = list
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = TestYandexAdsUIState(
            isAdsAvailable = adsRepository.isAvailableFlow.value == true,
            items = list
        )
    )

    private fun createList(): List<BaseListItem> {
        val list = mutableListOf<BaseListItem>()
        for (i in 0..100) {
            if (i % 5 == 0) {
                InlineBannerItem(
                    itemId = i,
                    adUnitId = AdsConstants.TEST_BANNER_ID
                )
            } else {
                TestAdsItem(itemId = i)
            }.let {
                list.add(it)
            }
        }

        return list
    }

}