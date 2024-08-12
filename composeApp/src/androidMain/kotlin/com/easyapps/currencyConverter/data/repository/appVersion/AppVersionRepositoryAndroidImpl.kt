package com.easyapps.currencyConverter.data.repository.appVersion

import com.easyapps.currencyConverter.BuildConfig
import com.easyapps.currencyConverter.core.common.isDebug
import com.easyapps.currencyConverter.core.common.isDev

class AppVersionRepositoryAndroidImpl : AppVersionRepository {

    override val appVersion: AppVersion

    init {
        val buildTypePart = if (isDebug()) "_debug" else ""
        val flavourPart = if (isDev()) "_dev" else ""
        appVersion = AppVersion(
            code = BuildConfig.VERSION_CODE,
            name = "${BuildConfig.VERSION_NAME}$flavourPart$buildTypePart"
        )
    }
}