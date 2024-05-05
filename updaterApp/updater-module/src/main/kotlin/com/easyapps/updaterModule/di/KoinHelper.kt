package com.easyapps.updaterModule.di

import com.easyapps.updaterModule.repository.UpdaterRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

object KoinHelper : KoinComponent {
    fun getUpdaterRepository(): UpdaterRepository {
        val repo by inject<UpdaterRepository>()
        return repo
    }
}