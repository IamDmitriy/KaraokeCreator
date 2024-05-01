package com.easyapps.currencyConverter.data.remoteDataSource.rates

import com.easyapps.currencyConverter.data.remoteDataSource.rates.models.RateInfoRemote

interface RatesRDS {
    suspend fun getCurrencyInfo(): RateInfoRemote
}