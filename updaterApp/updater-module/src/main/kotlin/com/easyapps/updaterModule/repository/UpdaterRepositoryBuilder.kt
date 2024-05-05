package com.easyapps.updaterModule.repository

class UpdaterRepositoryBuilder {

    fun build(): UpdaterRepository {
        return UpdaterRepositoryImpl()
    }

}