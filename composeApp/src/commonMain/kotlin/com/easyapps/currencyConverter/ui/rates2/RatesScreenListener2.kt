package com.easyapps.currencyConverter.ui.rates2

import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState

interface RatesScreenListener2 {

    fun onPreviousClicked()
    fun newBaseCurrencyValue(newValue: String)
    fun selectNewBaseCurrency(rateItemUiState: RateItemUiState)
    fun onItemSwiped(rateItemUiState: RateItemUiState)
    fun onItemReordered(startIndex: Int, endIndex: Int)
}