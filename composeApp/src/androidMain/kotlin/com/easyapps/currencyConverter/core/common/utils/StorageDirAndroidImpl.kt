package com.easyapps.currencyConverter.core.common.utils

import android.content.Context

class StorageDirAndroidImpl(
    context: Context
) : StorageDirProvider {
    override val storageDir: String = context.filesDir.path
}