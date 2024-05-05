package com.easyapps.updaterModule.remoteDataSource.firebase.core

import com.easyapps.updaterConsoleApp.remoteDataSource.firebase.core.FirestoreAppService
import com.google.cloud.storage.BlobId
import com.google.cloud.storage.BlobInfo
import java.io.File
import java.util.UUID

fun uploadFileToStorageAndGetUrl(
    file: File,
    service: FirestoreAppService,
    fileBucketPath: String,
    remoteFileName: String
): String? {
    return uploadFileToStorageAndGetUrl(
        byteArray = file.readBytes(),
        service = service,
        fileBucketPath = fileBucketPath,
        remoteFileName = remoteFileName
    )
}

fun uploadFileToStorageAndGetUrl(
    byteArray: ByteArray,
    service: FirestoreAppService,
    fileBucketPath: String,
    remoteFileName: String
): String? {

    val blobId = BlobId.of(
        service.fbProject.bucketName,
        "${fileBucketPath}/${remoteFileName}"
    )
    val token = UUID.randomUUID().toString()
    val blobInfo = BlobInfo.newBuilder(blobId)
        .setMetadata(mapOf(Pair("firebaseStorageDownloadTokens", token)))
        .build()

    val bucket = service.bucket
    val blob = bucket.storage.create(blobInfo, byteArray)

    return if (blob.exists()) {
        "https://firebasestorage.googleapis.com/v0/b/" + bucket.name + "/o/" + fileBucketPath + "%2F" + remoteFileName + "?alt=media&token=" + token
    } else {
        null
    }
}