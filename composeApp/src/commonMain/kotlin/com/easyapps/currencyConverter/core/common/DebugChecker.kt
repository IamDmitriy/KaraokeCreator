package com.easyapps.currencyConverter.core.common

expect fun isDebug(): Boolean

expect fun isDev(): Boolean

val isAnyTestVersion: Boolean
    get() = isDev() || isDebug()