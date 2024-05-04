package com.easyapps.currencyConverter.data.remoteDataSource.firebaseStorage

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

interface FirebaseStorageRDS

class FirebaseStorageRDSImpl : FirebaseStorageRDS, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO()

    init {
        start()
    }

    private fun start() {
        launch {

            // Firebase.storage.

        }
    }

}