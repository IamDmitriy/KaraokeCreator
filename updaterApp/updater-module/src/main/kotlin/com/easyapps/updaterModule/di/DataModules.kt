package com.easyapps.updaterModule.di

import com.easyapps.updaterModule.remoteDataSource.firebase.FirebaseRDSImpl
import com.easyapps.updaterModule.remoteDataSource.firebase.core.FbProject
import com.easyapps.updaterModule.remoteDataSource.firebase.core.FirestoreAppService
import com.easyapps.updaterModule.remoteDataSource.ratesCBRImpl.builder.RatesRDSCBRBuilder
import com.easyapps.updaterModule.repository.UpdaterRepository
import com.easyapps.updaterModule.repository.UpdaterRepositoryImpl
import org.koin.dsl.module

private val fbProject = FbProject(
    bucketName = "currencyconverter-4267a.appspot.com",
    projectName = "currencyConverter",
    isApkAvailable = true
)

private val firebaseModule = module {
    single {
        this.javaClass.getResourceAsStream("/currencyconverter-admin-key.json")?.let { it1 ->
            FirestoreAppService(
                fbProject = fbProject,
                inputStream = it1
            )
        }
    }
}

private val remoteDataSourceModule = module {
    single {
        RatesRDSCBRBuilder().build()
    }

    single {
        FirebaseRDSImpl(
            firebaseAppService = get()
        )
    }

}

private val repositoryModule = module {
    single<UpdaterRepository> {
        UpdaterRepositoryImpl(
            ratesRDS = get(),
            firebaseRDS = get<FirebaseRDSImpl>()
        )
    }
}

val dataModules = repositoryModule + remoteDataSourceModule + firebaseModule
