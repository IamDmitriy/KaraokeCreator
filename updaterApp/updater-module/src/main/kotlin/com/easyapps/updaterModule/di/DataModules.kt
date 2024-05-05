package com.easyapps.updaterModule.di

import com.easyapps.updaterModule.remoteDataSource.ratesCBRImpl.builder.RatesRDSCBRBuilder
import com.easyapps.updaterModule.repository.UpdaterRepository
import com.easyapps.updaterModule.repository.UpdaterRepositoryImpl
import org.koin.dsl.module

private val remoteDataSourceModule = module {
    single {
        RatesRDSCBRBuilder().build()
    }

}

private val repositoryModule = module {
    single<UpdaterRepository> {
        UpdaterRepositoryImpl(
            ratesRDS = get(),
            firebaseRDS = get()
        )
    }
}

val dataModules = repositoryModule + remoteDataSourceModule
