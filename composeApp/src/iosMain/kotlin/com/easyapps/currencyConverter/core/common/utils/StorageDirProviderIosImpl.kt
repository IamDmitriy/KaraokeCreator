package com.easyapps.currencyConverter.core.common.utils

import io.github.xxfast.kstore.file.utils.DocumentDirectory
import io.github.xxfast.kstore.utils.ExperimentalKStoreApi
import platform.Foundation.NSFileManager

class StorageDirProviderIosImpl : StorageDirProvider {
    @OptIn(ExperimentalKStoreApi::class)
    override val storageDir: String = NSFileManager.defaultManager.DocumentDirectory?.relativePath!!
}