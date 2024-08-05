package com.easyapps.currencyConverter.ui.rates2

import com.easyapps.currencyConverter.ui.rates2.models.RateItemUIState

interface RatesScreenListener2 {

    fun onPreviousClicked()
    fun newBaseCurrencyValue(newValue: String)
    fun selectNewBaseCurrency(rateItemUIState: RateItemUIState)
    fun onItemSwiped(rateItemUIState: RateItemUIState)
    fun onItemReordered(startIndex: Int, endIndex: Int)
}