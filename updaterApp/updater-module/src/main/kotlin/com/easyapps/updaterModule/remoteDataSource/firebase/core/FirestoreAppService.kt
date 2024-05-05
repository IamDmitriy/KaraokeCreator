package com.easyapps.updaterModule.remoteDataSource.firebase.core

import com.google.auth.oauth2.GoogleCredentials
import com.google.cloud.firestore.Firestore
import com.google.cloud.storage.Bucket
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.cloud.FirestoreClient
import com.google.firebase.cloud.StorageClient
import java.io.FileInputStream

class FirestoreAppService(
    appName: String,
    bucketName: String,
    val keyPath: String,
    val fbProject: FbProject
) {
    val db: Firestore
    val bucket: Bucket
    val app: FirebaseApp

    init {
        val serviceAccount = FileInputStream(keyPath)

        val options: FirebaseOptions = FirebaseOptions.builder()
            .setCredentials(GoogleCredentials.fromStream(serviceAccount))
            .setStorageBucket(bucketName)
            .build()

        app = FirebaseApp.initializeApp(options, appName)

        db = FirestoreClient.getFirestore(app)

        bucket = StorageClient.getInstance(app).bucket()
    }


}
