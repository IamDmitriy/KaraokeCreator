package com.easyapps.currencyConverter

import android.app.Application
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.easyapps.currencyConverter.app.initAndroidApp
import com.easyapps.currencyConverter.core.common.isDebug
import com.easyapps.currencyConverter.core.common.utils.MyAntilog
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.APP_OPEN_AD_DEBUG_TAG
import io.github.aakira.napier.Napier

var isFirstOnCreateGlobal = false

class BaseApplication : Application() {

    override fun onCreate() {
        if (isDebug()) {
            Napier.base(MyAntilog())
        }

        ProcessLifecycleOwner.get().lifecycle.addObserver(
            object : DefaultLifecycleObserver {
                override fun onCreate(owner: LifecycleOwner) {
                    super.onCreate(owner)
                    isFirstOnCreateGlobal = true
                    log("ProcessLifecycleOwner onCreate", APP_OPEN_AD_DEBUG_TAG)
                }
            }
        )
        super.onCreate()

        val isFirstOnCreate = isFirstOnCreateGlobal
        log(
            "BaseApplication on create isFirstOnCreate = $isFirstOnCreate isFirstOnCreateGlobal = $isFirstOnCreateGlobal",
            APP_OPEN_AD_DEBUG_TAG
        )

        isFirstOnCreateGlobal = false

        initAndroidApp(application = this, isFirstOnCreate = isFirstOnCreate)
    }
}