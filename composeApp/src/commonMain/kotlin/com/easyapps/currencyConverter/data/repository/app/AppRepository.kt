package com.easyapps.currencyConverter.data.repository.app

interface AppRepository {

    val isFirstLaunch: Boolean

    val launchCount: Int
    fun incrementLaunchCount()

}