package com.easyapps.currencyConverter.data.localDataSource.app

import com.russhwolf.settings.Settings

class AppLDSImpl(
    settings: Settings
) : AppLDS {

    companion object {
        const val IS_FIRST_LAUNCH_KEY = "aldsi_is_first_launch_key"
    }

    override val isFirstLaunch = settings.getBoolean(key = IS_FIRST_LAUNCH_KEY, true)

    init {
        if (isFirstLaunch) {
            settings.putBoolean(IS_FIRST_LAUNCH_KEY, false)
        }
    }
}