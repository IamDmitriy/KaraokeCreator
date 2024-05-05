package com.easyapps.updaterModule.remoteDataSource.firebase

import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateInfoRemote

interface FirebaseRDS {
    suspend fun saveRateInfo(rateInfoRemote: RateInfoRemote)
}