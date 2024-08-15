package com.easyapps.currencyConverter.data.repository.appVersion

import com.easyapps.currencyConverter.core.common.isDebug
import com.easyapps.currencyConverter.core.common.isDev
import platform.Foundation.NSBundle

class AppVersionRepositoryIOSImpl : AppVersionRepository {

    override val appVersion: AppVersion

    init {
        val buildTypePart = if (isDebug()) "_debug" else ""
        val flavourPart = if (isDev()) "_dev" else ""
        val infoDictionary = NSBundle.mainBundle.infoDictionary
        val code = (infoDictionary?.get("CFBundleVersion") as? Int) ?: -1
        val name = (infoDictionary?.get("CFBundleShortVersionString") as? String) ?: "Unknown"

        appVersion = AppVersion(
            code = code,
            name = "$name$flavourPart$buildTypePart"
        )
    }
}