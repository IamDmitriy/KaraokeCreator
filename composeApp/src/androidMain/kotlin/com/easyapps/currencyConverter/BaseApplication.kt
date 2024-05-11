package com.easyapps.currencyConverter

import android.app.Application
import com.easyapps.currencyConverter.app.initAndroidApp

class BaseApplication : Application() {

    override fun onCreate() {

        super.onCreate()

        initAndroidApp(application = this)
    }
}