package com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface

import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models.RateInfoRemote

interface RatesRDS {
    suspend fun getRateInfo(): RateInfoRemote
}