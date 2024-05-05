package com.example.updaterandroidapp.remoteDataSource.firebase

import com.easyapps.updaterModule.remoteDataSource.firebase.FirebaseRDS
import com.easyapps.updaterModule.remoteDataSource.firebase.toRateInfoDto
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateInfoRemote
import com.google.firebase.storage.FirebaseStorage
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToJsonElement
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class FirebaseMobileImpl(
    private val firebaseStorage: FirebaseStorage
) : FirebaseRDS {

    override suspend fun saveRateInfo(rateInfoRemote: RateInfoRemote) {
        val ref = firebaseStorage.getReference("currencyRate").child(
            System.currentTimeMillis().toString() + ".json"
        )
        val dtoModel = rateInfoRemote.toRateInfoDto()
        val json = Json.encodeToJsonElement(dtoModel).toString()
        val byteArray = json.toByteArray(Charsets.UTF_8)

        suspendCoroutine { continuation ->
            ref.putBytes(byteArray).addOnCompleteListener {
                if (it.isSuccessful) {
                    continuation.resume(Unit)
                }

                if (it.isCanceled) {
                    continuation.resumeWithException(it.exception ?: Exception())
                }
            }
        }


    }
}
