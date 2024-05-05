package com.easyapps.updaterModule.remoteDataSource.firebase.core

import kotlinx.serialization.Serializable

@Serializable
data class FbProject(
    val bucketName: String,
    val projectName: String,
    val isApkAvailable: Boolean = true
) {
    val id = projectName
}