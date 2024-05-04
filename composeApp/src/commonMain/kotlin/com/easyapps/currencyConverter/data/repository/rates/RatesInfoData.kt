package com.easyapps.currencyConverter.data.repository.rates

data class RatesInfoData(
    val lastUpdateMs: Long,
    val baseRateItem: RateItem,
    val rateItems: List<RateItem>
)