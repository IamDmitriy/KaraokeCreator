package com.easyapps.currencyConverter.app

import com.easyapps.currencyConverter.di.KoinHelper

fun initCommonApp(isFirstOnCreate: Boolean) {
    if (isFirstOnCreate) {
        KoinHelper.getAppRepository().incrementLaunchCount()
    }
}