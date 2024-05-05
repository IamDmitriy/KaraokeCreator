package com.easyapps.updaterModule

import com.easyapps.updaterModule.di.appModules
import com.easyapps.updaterModule.repository.UpdaterRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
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

object KoinHelper : KoinComponent {
    fun getUpdaterRepository(): UpdaterRepository {
        val repo by inject<UpdaterRepository>()
        return repo
    }
}