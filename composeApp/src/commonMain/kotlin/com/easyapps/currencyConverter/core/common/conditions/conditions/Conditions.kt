package com.easyapps.currencyConverter.core.common.conditions.conditions

import com.easyapps.currencyConverter.core.common.models.Platform
import kotlinx.datetime.Clock.System.now
import kotlinx.serialization.Serializable

@Serializable
data class Conditions(
    val enabled: Boolean,
    val appVersions: List<Int>? = null,
    val appVersionsNot: List<Int>? = null,
    val minAppVersion: Int? = null,
    val maxAppVersion: Int? = null,
    val startDateMs: Long? = null,
    val endDateMs: Long? = null,
    val platform: Platform? = null
) {

    companion object {
        val default = Conditions(enabled = true)
    }

    fun check(params: ConditionsCheckParams): Boolean {
        if (!enabled) return false

        val versionCode = params.appVersion.code
        val now = now().toEpochMilliseconds()

        // check current app version
        if (appVersions != null && !appVersions.contains(versionCode)) {
            return false
        }

        if (appVersionsNot != null && appVersionsNot.contains(versionCode)) {
            return false
        }

        if (minAppVersion != null && versionCode < minAppVersion) {
            return false
        }

        if (maxAppVersion != null && versionCode > maxAppVersion) {
            return false
        }

        if (startDateMs != null && now < startDateMs) {
            return false
        }

        if (endDateMs != null && now >= endDateMs) {
            return false
        }

        /*  if (installIds != null && !installIds.containsIgnoreCase(other = params.installId)) {
              return false
          }

          if (installIdsNot != null && installIdsNot.containsIgnoreCase(other = params.installId)) {
              return false
          }

          if (deviceUUIDs != null && !deviceUUIDs.containsIgnoreCase(other = params.deviceUUID)) {
              return false
          }

          if (deviceUUIDsNot != null && deviceUUIDsNot.containsIgnoreCase(other = params.deviceUUID)) {
              return false
          }*/

        return true
    }
}
