package com.easyapps.currencyConverter.core.ui

import androidx.compose.runtime.MutableState

fun <T> MutableState<T>.update(updateFun: (value: T) -> T) {
    value = updateFun(value)
}