package com.easyapps.updaterConsoleApp.remoteDataSource.firebase

import com.easyapps.updaterConsoleApp.remoteDataSource.firebase.core.FirestoreAppService
import com.easyapps.updaterModule.remoteDataSource.firebase.FirebaseRDS
import com.easyapps.updaterModule.remoteDataSource.firebase.core.uploadFileToStorageAndGetUrl
import com.easyapps.updaterModule.remoteDataSource.firebase.toRateInfoDto
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateInfoRemote
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToJsonElement

class FirebaseRDSImpl(
    private val firebaseAppService: FirestoreAppService
) : FirebaseRDS {

    override suspend fun saveRateInfo(rateInfoRemote: RateInfoRemote) {
        val dtoModel = rateInfoRemote.toRateInfoDto()
        val json = Json.encodeToJsonElement(dtoModel).toString()

        val byteArray = json.toByteArray(Charsets.UTF_8)

        uploadFileToStorageAndGetUrl(
            byteArray = byteArray,
            service = firebaseAppService,
            fileBucketPath = "currencyRate",
            remoteFileName = System.currentTimeMillis().toString() + ".json"
        )

    }
}