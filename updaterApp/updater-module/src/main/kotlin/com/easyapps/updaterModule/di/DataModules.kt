package com.easyapps.updaterModule.di

import com.easyapps.updaterModule.remoteDataSource.firebase.FirebaseRDSImpl
import com.easyapps.updaterModule.remoteDataSource.firebase.core.FbProject
import com.easyapps.updaterModule.remoteDataSource.firebase.core.FirestoreServicesHolder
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
        FirestoreServicesHolder(
            // TODO тут надо подумать как мне запаковать это всё в билд
            mapOf(
                fbProject to "/Users/ohapkin/Desktop/M3/6. Programming/ObsidianStorage/11.Tech/02.Проекты/2. Активные/Конвертер валют/Firebase Admin Key/currencyconverter-admin-key.json"
            )
        )
    }

}

private val remoteDataSourceModule = module {
    single {
        RatesRDSCBRBuilder().build()
    }

    single {
        FirebaseRDSImpl(
            firebaseAppService = get<FirestoreServicesHolder>()
                .getServiceByProject(fbProject = fbProject)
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
