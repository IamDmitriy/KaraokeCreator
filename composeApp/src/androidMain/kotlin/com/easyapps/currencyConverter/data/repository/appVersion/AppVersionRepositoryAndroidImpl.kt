package com.easyapps.currencyConverter.data.repository.appVersion

import com.easyapps.currencyConverter.BuildConfig

class AppVersionRepositoryAndroidImpl : AppVersionRepository {

    override val appVersion: AppVersion = AppVersion(
        code = BuildConfig.VERSION_CODE,
        name = BuildConfig.VERSION_NAME
    )
}