package com.easyapps.currencyConverter.data.repository.rates

data class RatesInfoData(
    val lastUpdateMs: Long,
    val baseRateItem: RateItem,
    val rateItems: List<RateItem>
) {
    companion object {
        val default = RatesInfoData(
            lastUpdateMs = 0L,
            baseRateItem = RateItem.default,
            rateItems = emptyList()
        )
    }
}