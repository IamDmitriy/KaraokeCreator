package com.easyapps.currencyConverter.data.localDataSource.app

import com.russhwolf.settings.Settings

class AppLDSImpl(
    private val settings: Settings
) : AppLDS {

    companion object {
        const val IS_FIRST_LAUNCH_KEY = "aldsi_is_first_launch_key"
        const val LAUNCH_COUNT_KEY = "aldsi_launch_count_key"
    }

    override val isFirstLaunch = settings.getBoolean(key = IS_FIRST_LAUNCH_KEY, true)
    override var launchCount: Int = settings.getInt(LAUNCH_COUNT_KEY, defaultValue = 0)

    override fun incrementLaunchCount() {
        launchCount++
        settings.putInt(LAUNCH_COUNT_KEY, launchCount)
    }

    init {
        if (isFirstLaunch) {
            settings.putBoolean(IS_FIRST_LAUNCH_KEY, false)
        }
    }
}