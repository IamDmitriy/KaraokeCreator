package com.easyapps.updaterModule.repository

import com.easyapps.updaterModule.remoteDataSource.firebase.FirebaseRDS
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.RatesRDS
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

internal class UpdaterRepositoryImpl(
    private val ratesRDS: RatesRDS,
    private val firebaseRDS: FirebaseRDS
) : UpdaterRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = Dispatchers.IO + Job()

    override fun startUpdateTask() {
        TODO("Not yet implemented")
    }

    override fun setSettings(settings: UpdaterSettings) {
        TODO("Not yet implemented")
    }

    override fun updateAsync() {
        launch {
            updateSync()
        }
    }

    override suspend fun updateSync() {
        // Идём в апишку и получаем данные - через RateApi
        // На выходе мы получаем финальные модельки, то есть весь мапинг будет внутри апишки
        // Теперь грузим всё в фаербэйс сторедж - опять же делаем это через FBRDS

        val rateInfoRemote = ratesRDS.getRateInfo()
        firebaseRDS.saveRateInfo(rateInfoRemote = rateInfoRemote)
    }

}