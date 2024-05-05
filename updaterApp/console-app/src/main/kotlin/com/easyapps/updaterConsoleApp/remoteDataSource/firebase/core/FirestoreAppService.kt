package com.easyapps.updaterConsoleApp.remoteDataSource.firebase.core

import com.easyapps.updaterModule.remoteDataSource.firebase.core.FbProject
import com.google.auth.oauth2.GoogleCredentials
import com.google.cloud.firestore.Firestore
import com.google.cloud.storage.Bucket
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.cloud.FirestoreClient
import com.google.firebase.cloud.StorageClient
import java.io.InputStream

class FirestoreAppService(
    private val inputStream: InputStream,
    val fbProject: FbProject
) {
    val db: Firestore
    val bucket: Bucket
    val app: FirebaseApp

    init {
        val serviceAccount = inputStream

        val options: FirebaseOptions = FirebaseOptions.builder()
            .setCredentials(GoogleCredentials.fromStream(serviceAccount))
            .setStorageBucket(fbProject.bucketName)
            .build()

        app = FirebaseApp.initializeApp(options, fbProject.projectName)

        db = FirestoreClient.getFirestore(app)

        bucket = StorageClient.getInstance(app).bucket()
    }


}
