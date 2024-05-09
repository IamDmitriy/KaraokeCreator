package com.easyapps.updaterModule.repository

interface UpdaterRepository {
    fun setSettings(settings: UpdaterSettings)
    fun startUpdateTask()

    fun updateAsync()
    suspend fun updateSync()
}