package com.easyapps.currencyConverter.ui.testYandexAds

import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.data.repository.ads.AdsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class TestYandexAdsViewModel(
    private val adsRepository: AdsRepository
) : BaseViewModel() {

    val uiStateFlow = adsRepository.isAvailableFlow.map {
        TestYandexAdsUIState(
            isAdsAvailable = it
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = TestYandexAdsUIState(
            isAdsAvailable = adsRepository.isAvailableFlow.value
        )
    )

}