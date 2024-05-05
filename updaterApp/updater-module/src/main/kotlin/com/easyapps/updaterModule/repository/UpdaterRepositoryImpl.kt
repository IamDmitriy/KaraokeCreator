package com.easyapps.updaterModule.repository

import com.easyapps.updaterModule.remoteDataSource.firebase.FirebaseRDS
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.RatesRDS

internal class UpdaterRepositoryImpl(
    private val ratesRDS: RatesRDS,
    private val firebaseRDS: FirebaseRDS
) : UpdaterRepository {

    override fun startUpdateTask() {
        TODO("Not yet implemented")
    }

    override fun setSettings(settings: UpdaterSettings) {
        TODO("Not yet implemented")
    }

    override suspend fun updateSync() {
        // Идём в апишку и получаем данные - через RateApi
        // На выходе мы получаем финальные модельки, то есть весь мапинг будет внутри апишки
        // Теперь грузим всё в фаербэйс сторедж - опять же делаем это через FBRDS

        val rateInfoRemote = ratesRDS.getRateInfo()
        firebaseRDS.saveRateInfo(rateInfoRemote = rateInfoRemote)
    }

}