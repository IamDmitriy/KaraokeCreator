package com.easyapps.updaterModule.remoteDataSource.ratesInterface

import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateInfoRemote

interface RatesRDS {
    suspend fun getRateInfo(): RateInfoRemote
}