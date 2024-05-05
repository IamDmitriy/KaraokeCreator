package com.easyapps.updaterModule

import com.easyapps.updaterModule.di.KoinHelper
import com.easyapps.updaterModule.di.appModules
import com.easyapps.updaterModule.repository.UpdaterRepository
import org.koin.core.context.startKoin
import org.koin.core.module.Module

object UpdaterModuleApp {

    fun init(koinModule: Module) {
        startKoin {
            modules(appModules + koinModule)
        }
    }

    fun getUpdaterRepository(): UpdaterRepository {
        return KoinHelper.getUpdaterRepository()
    }

}