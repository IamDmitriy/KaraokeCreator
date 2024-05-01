package com.easyapps.currencyConverter.data.repository.rates

// Модель с базовой валютой и инфой по каждой валюте
data class RatesInfoData(
    val lastUpdateMs: Long,
    val baseCurrency: CurrencyData,
    val currencies: List<CurrencyData>
)