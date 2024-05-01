package com.easyapps.currencyConverter.core.common.resource

import kotlinx.coroutines.flow.StateFlow

val <T> StateFlow<Resource<T>>.successData: T?
    get() = when (value.status) {
        ResourceStatus.ERROR -> null
        ResourceStatus.LOADING -> null
        ResourceStatus.SUCCESS -> value.requireData()
    }