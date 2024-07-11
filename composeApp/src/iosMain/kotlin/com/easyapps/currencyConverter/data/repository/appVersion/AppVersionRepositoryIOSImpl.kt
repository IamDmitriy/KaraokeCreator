package com.easyapps.currencyConverter.data.repository.appVersion

import platform.Foundation.NSBundle

class AppVersionRepositoryIOSImpl : AppVersionRepository {

    override val appVersion: AppVersion = NSBundle
        .mainBundle
        .infoDictionary
        .let {
            AppVersion(
                code = (it?.get("CFBundleVersion") as? Int) ?: -1,
                name = (it?.get("CFBundleShortVersionString") as? String) ?: "Unknown"
            )
        }
}