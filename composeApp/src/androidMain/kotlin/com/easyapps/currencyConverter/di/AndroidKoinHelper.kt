package com.easyapps.currencyConverter.di

import android.app.Application
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.GoogleBillingRDS
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

object AndroidKoinHelper : KoinComponent {

    fun getApplication(): Application {
        val app: Application by inject()
        return app
    }

    fun getGoogleBillingRDS(): GoogleBillingRDS {
        val googleBillingRDS: GoogleBillingRDS by inject()
        return googleBillingRDS
    }

}