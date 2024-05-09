package com.example.updaterandroidapp

import android.app.Application
import com.easyapps.updaterModule.UpdaterModuleApp
import com.easyapps.updaterModule.remoteDataSource.firebase.FirebaseRDS
import com.example.updaterandroidapp.di.appModules
import com.example.updaterandroidapp.remoteDataSource.firebase.FirebaseMobileImpl
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.FirebaseStorage
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.dsl.module

class BaseApp : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@BaseApp)
            modules(appModules)
        }

        UpdaterModuleApp.init(
            koinModule = module {
                single<FirebaseRDS> {
                    FirebaseMobileImpl(
                        firebaseAuth = Firebase.auth,
                        firebaseStorage = FirebaseStorage.getInstance()
                    )
                }
            }
        )
    }

}