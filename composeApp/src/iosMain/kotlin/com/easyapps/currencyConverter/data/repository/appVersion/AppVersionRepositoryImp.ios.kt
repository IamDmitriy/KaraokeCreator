package com.easyapps.currencyConverter.data.repository.appVersion

import com.easyapps.currencyConverter.core.common.utils.log
import platform.Foundation.NSBundle

class AppVersionRepositoryIOS : AppVersionRepository {
    override val appVersion: AppVersion = AppVersion(
        code = 0, // TODO а у них может быть строка??

    )

    init {
        NSBundle.mainBundle.infoDictionary?["CFBundleVersion"] as? String ?: "Unknown"
        log(, "VERSION")
    }
}