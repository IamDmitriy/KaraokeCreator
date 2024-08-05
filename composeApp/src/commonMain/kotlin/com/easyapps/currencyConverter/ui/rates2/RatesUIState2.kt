package com.easyapps.currencyConverter.ui.rates2

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import com.easyapps.currencyConverter.ui.rates2.models.BaseRatesListItem
import com.easyapps.currencyConverter.ui.rates2.models.RateItemUIState

sealed interface RatesUIState2 {

    companion object {
        val default = Loading
    }

    data object Loading : RatesUIState2

    data class Success(
        val lastUpdateTW: TextWrapper,
        val listItems: List<BaseRatesListItem>,
        val baseRateItemUiState: RateItemUIState
    ) : RatesUIState2

    data class Error(
        val errorText: String
    ) : RatesUIState2
}