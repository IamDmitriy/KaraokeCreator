package com.easyapps.updaterModule.remoteDataSource.firebase.core

import java.io.File
import java.io.FileNotFoundException

class FirestoreServicesHolder(
    fbProjectWithKeyPathMap: Map<FbProject, String>
) {
    private var cache: Map<String, FirestoreAppService> = emptyMap()
    private var _fbProjectWithKeyPath: Map<FbProject, String> = emptyMap()

    init {
        updateKeyPaths(fbProjectWithKeyPathMap)
    }

    fun getServiceByProject(fbProject: FbProject): FirestoreAppService {
        val service = cache[fbProject.projectName] ?: return createService(fbProject = fbProject)
        val oldPath =
            _fbProjectWithKeyPath[fbProject] ?: throw notFoundPathToKey(fbProject = fbProject)

        return if (oldPath == service.keyPath) {
            service
        } else {
            createService(fbProject = fbProject)
        }
    }

    fun updateKeyPaths(fbProjectWithKeyPathMap: Map<FbProject, String>) {
        val oldCache = cache
        val newCache = mutableMapOf<String, FirestoreAppService>()

        fbProjectWithKeyPathMap.keys.forEach {
            if (!fbProjectWithKeyPathMap.containsKey(it)) {
                throw notFoundPathToKey(fbProject = it)
            }
        }

        fbProjectWithKeyPathMap.forEach {
            val fbProject = it.key
            val newKeyPath = it.value

            if (!File(newKeyPath).exists()) {
                throw FileNotFoundException("Файл ключа до проекта ${fbProject.projectName} не существует")
            }

            oldCache[fbProject.projectName]?.apply {
                if (keyPath != newKeyPath) {
                    app.delete()
                } else {
                    newCache[fbProject.projectName] = this
                }
            }
        }
        cache = newCache

        _fbProjectWithKeyPath = fbProjectWithKeyPathMap
    }

    /**
     * Метод создаёт, пересоздаёт и кладёт в кэш новый FirestoreAppService
     * */
    private fun createService(fbProject: FbProject): FirestoreAppService {
        val newCache = cache.toMutableMap()
        val oldService = newCache[fbProject.projectName]
        if (oldService != null) { //Если сервис существует, то зачищаем его
            oldService.app.delete()
            newCache.remove(fbProject.projectName)
        }

        val keyPath =
            _fbProjectWithKeyPath[fbProject] ?: throw notFoundPathToKey(fbProject = fbProject)

        val service = FirestoreAppService(
            appName = fbProject.projectName,
            keyPath = keyPath,
            fbProject = fbProject,
            bucketName = fbProject.bucketName
        )
        newCache[fbProject.projectName] = service
        cache = newCache
        return service
    }

    private fun notFoundPathToKey(fbProject: FbProject): Exception {
        throw Exception("Не найден путь до ключа проекта ${fbProject.projectName}")
    }
}