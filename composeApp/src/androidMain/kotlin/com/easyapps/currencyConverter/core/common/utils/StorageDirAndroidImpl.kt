package com.easyapps.currencyConverter.core.common.utils

import android.app.Application

class StorageDirAndroidImpl(
    application: Application
) : StorageDirProvider {
    override val storageDir: String = application.filesDir.path
}