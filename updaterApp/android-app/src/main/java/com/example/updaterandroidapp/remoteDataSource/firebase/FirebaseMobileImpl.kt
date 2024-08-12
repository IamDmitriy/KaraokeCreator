package com.example.updaterandroidapp.remoteDataSource.firebase

import com.easyapps.updaterModule.remoteDataSource.firebase.FirebaseRDS
import com.easyapps.updaterModule.remoteDataSource.firebase.toRateInfoDto
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateInfoRemote
import com.example.updaterandroidapp.LocalConstants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.storage.FirebaseStorage
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToJsonElement
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

@OptIn(ExperimentalSerializationApi::class)
private val json1 = Json {
    explicitNulls = false
}

class FirebaseMobileImpl(
    private val firebaseAuth: FirebaseAuth,
    private val firebaseStorage: FirebaseStorage
) : FirebaseRDS {

    @OptIn(ExperimentalSerializationApi::class)
    override suspend fun saveRateInfo(rateInfoRemote: RateInfoRemote) {
        if (firebaseAuth.currentUser == null) {
            suspendCoroutine { continuation ->
                firebaseAuth.signInWithEmailAndPassword(
                    LocalConstants.FB_EMAIL,
                    LocalConstants.FB_PASSWORD
                ).addOnCompleteListener {
                    if (it.isSuccessful) {
                        continuation.resume(Unit)
                    } else {
                        continuation.resumeWithException(
                            it.exception ?: Exception("Что-то пошло не так при авторизации")
                        )
                    }
                }
            }
        }

        val ref = firebaseStorage.getReference("currencyRate").child(
            System.currentTimeMillis().toString() + ".json"
        )
        val dtoModel = rateInfoRemote.toRateInfoDto()
        val json = json1.encodeToJsonElement(dtoModel).toString()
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
