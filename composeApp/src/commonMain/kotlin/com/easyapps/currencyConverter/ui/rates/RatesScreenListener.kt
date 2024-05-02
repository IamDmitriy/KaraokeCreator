package com.easyapps.currencyConverter.ui.rates

import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState

interface RatesScreenListener {
    fun newBaseCurrencyValue(newValue: String)
    fun selectNewBaseCurrency(rateItemUiState: RateItemUiState)
    fun onItemSwiped(rateItemUiState: RateItemUiState)
    fun onNewSearchQuery(query: String)
    fun onItemReordered(startIndex: Int, endIndex: Int)
}

val defaultRatesScreenListener = object : RatesScreenListener {
    override fun newBaseCurrencyValue(newValue: String) = Unit

    override fun selectNewBaseCurrency(rateItemUiState: RateItemUiState) = Unit

    override fun onItemSwiped(rateItemUiState: RateItemUiState) = Unit

    override fun onNewSearchQuery(query: String) = Unit

    override fun onItemReordered(startIndex: Int, endIndex: Int) = Unit
}