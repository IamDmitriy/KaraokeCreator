package com.easyapps.currencyConverter.core.common.resource

import kotlinx.coroutines.flow.StateFlow

val <T> StateFlow<Resource<T>>.successData: T?
    get() = when (value.status) {
        ResourceStatus.INIT -> null
        ResourceStatus.ERROR -> null
        ResourceStatus.LOADING -> null
        ResourceStatus.SUCCESS -> value.requireData()
    }

fun <T> Resource<T>?.loading(): Resource<T> {
    return Resource.loading(
        data = this?.data,
        error = this?.error
    )
}

fun <T> Resource<T>?.error(throwable: Throwable): Resource<T> {
    return Resource.error(
        data = this?.data,
        throwable = throwable
    )
}