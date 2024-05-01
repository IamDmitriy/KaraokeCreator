package com.easyapps.currencyConverter.core.common

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

// TODO надо изучить какой диспачер использовать на ios
actual fun getDispatcherAsIO(): CoroutineDispatcher = Dispatchers.Default