package com.easyapps.currencyConverter.data.remoteDataSource.firebaseStorage

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.FIREBASE_STORAGE_DEBUG_TAG
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.storage.storage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

// TODO чисто для теста
interface FirebaseStorageRDS

class FirebaseStorageRDSImpl : FirebaseStorageRDS, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO()

    init {
        start()
    }

    private fun start() {
        launch {
            val storage = Firebase.storage
            val ref = storage.reference("currencyRate")
            log("ref = $ref", FIREBASE_STORAGE_DEBUG_TAG)
            ref.listAll().items.forEach {
                log(it.name, FIREBASE_STORAGE_DEBUG_TAG)
                log(it.getDownloadUrl(), FIREBASE_STORAGE_DEBUG_TAG)
            }
        }
    }

}