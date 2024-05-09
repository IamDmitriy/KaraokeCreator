package com.example.updaterandroidapp.di

import android.content.Context
import com.example.updaterandroidapp.ui.main.MainViewModel
import org.koin.android.ext.koin.androidApplication
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {

    single {
        androidApplication().getSharedPreferences(
            "mainsp",
            Context.MODE_PRIVATE
        )
    }

}

val uiModule = module {
    viewModel {
        MainViewModel(
            application = androidApplication(),
            preferences = get()
        )
    }
}

val appModules = uiModule + dataModule