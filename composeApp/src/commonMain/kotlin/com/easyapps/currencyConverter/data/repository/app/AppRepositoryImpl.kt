package com.easyapps.currencyConverter.data.repository.app

import com.easyapps.currencyConverter.data.localDataSource.app.AppLDS

class AppRepositoryImpl(
    appLDS: AppLDS
) : AppRepository {

    override val isFirstLaunch: Boolean = appLDS.isFirstLaunch
}