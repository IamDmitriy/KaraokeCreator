package com.easyapps.currencyConverter.ui.rates2

import com.easyapps.currencyConverter.ui.rates.models.BaseListItem
import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState

sealed interface RatesUIState2 {

    companion object {
        val default = Loading
    }

    data object Loading : RatesUIState2

    data class Success(
        val infoText: String,
        val listItems: List<BaseListItem>,
        val baseRateItemUiState: RateItemUiState
    ) : RatesUIState2

    data class Error(
        val errorText: String
    ) : RatesUIState2
}