package com.easyapps.currencyConverter.core.ui

import kotlinx.coroutines.CancellationException

inline fun <T> Result<T>.onFailureWithoutCancellationException(action: (exception: Throwable) -> Unit) {
    exceptionOrNull()?.let { throwable ->
        if (throwable is CancellationException) {
            throwable.cause?.let { action(it) }
        } else {
            action(throwable)
        }
    }
}