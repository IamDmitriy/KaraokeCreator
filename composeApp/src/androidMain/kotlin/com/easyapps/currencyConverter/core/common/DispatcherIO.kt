package com.easyapps.currencyConverter.core.common

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

actual fun getDispatcherAsIO(): CoroutineDispatcher = Dispatchers.IO