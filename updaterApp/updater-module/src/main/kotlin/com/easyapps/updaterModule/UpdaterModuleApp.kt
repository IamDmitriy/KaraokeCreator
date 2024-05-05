package com.easyapps.updaterModule

import com.easyapps.updaterModule.di.KoinHelper
import com.easyapps.updaterModule.di.appModules
import com.easyapps.updaterModule.repository.UpdaterRepository
import org.koin.core.context.startKoin

object UpdaterModuleApp {

    init {
        startKoin {
            modules(appModules)
        }
    }

    fun getUpdaterRepository(): UpdaterRepository {
        return KoinHelper.getUpdaterRepository()
    }

}