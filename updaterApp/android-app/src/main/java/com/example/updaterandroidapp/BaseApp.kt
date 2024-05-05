package com.example.updaterandroidapp

import android.app.Application
import com.easyapps.updaterModule.UpdaterModuleApp
import com.easyapps.updaterModule.remoteDataSource.firebase.FirebaseRDS
import com.example.updaterandroidapp.remoteDataSource.firebase.FirebaseMobileImpl
import com.google.firebase.storage.FirebaseStorage
import org.koin.dsl.module

class BaseApp : Application() {

    override fun onCreate() {
        super.onCreate()

        UpdaterModuleApp.init(
            koinModule = module {
                single<FirebaseRDS> {
                    FirebaseMobileImpl(
                        firebaseStorage = FirebaseStorage.getInstance()
                    )
                }
            }
        )
    }

}