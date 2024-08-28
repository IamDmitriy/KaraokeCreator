package com.easyapps.currencyConverter.core.common.utils

import io.github.aakira.napier.Napier

const val LOGGER_TAG = "LOGGER_TAG"

fun log(message: String = "", tag: String = LOGGER_TAG, throwable: Throwable? = null) {
    Napier.d(message = message, throwable = throwable, tag = tag)
}