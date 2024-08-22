package com.easyapps.currencyConverter.data.localDataSource.app

interface AppLDS {
    val isFirstLaunch: Boolean
    val launchCount: Int
    fun incrementLaunchCount()
}