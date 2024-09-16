package com.easyapps.currencyConverter.data.repository.remoteSettings.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ConditionsResponse(
    @SerialName("enabled")
    val isEnabled: Boolean? = null,
    @SerialName("app_versions")
    val appVersions: List<Int>? = null,
    @SerialName("app_versions_not")
    val appVersionsNot: List<Int>? = null,
    @SerialName("min_app_version")
    val minAppVersion: Int? = null,
    @SerialName("max_app_version")
    val maxAppVersion: Int? = null,
    @SerialName("start_date_ms")
    val startDateMs: Long? = null,
    @SerialName("end_date_ms")
    val endDateMs: Long? = null,
    @SerialName("platform")
    val platform: String? = null,
    @SerialName("install_ids")
    val installIds: List<String>? = null,
    @SerialName("install_ids_not")
    val installIdsNot: List<String>? = null,
    @SerialName("device_uuid")
    val deviceUUIDs: List<String>? = null,
    @SerialName("device_uuid_not")
    val deviceUUIDsNot: List<String>? = null,
)