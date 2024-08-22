package com.easyapps.currencyConverter.data.repository.app

import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.localDataSource.app.AppLDS
import com.easyapps.currencyConverter.model.APP_OPEN_AD_DEBUG_TAG

class AppRepositoryImpl(
    private val appLDS: AppLDS
) : AppRepository {

    override val isFirstLaunch: Boolean = appLDS.isFirstLaunch
    override val launchCount: Int = appLDS.launchCount

    override fun incrementLaunchCount() {
        log(
            "incrementLaunchCount",
            APP_OPEN_AD_DEBUG_TAG
        )
        appLDS.incrementLaunchCount()
    }
}