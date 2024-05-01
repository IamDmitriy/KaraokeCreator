package com.easyapps.currencyConverter.ui.rates.models

sealed class RatesScreenUiState {
    data object Loading : RatesScreenUiState()
    data class Success(
        val infoText: String,
        val listItems: List<BaseListItem>,
        val baseRateItemUiState: RateItemUiState
    ) : RatesScreenUiState()

    data class Error(
        val errorText: String
    ) : RatesScreenUiState()
}

val defaultRatesScreenUiState = RatesScreenUiState.Loading