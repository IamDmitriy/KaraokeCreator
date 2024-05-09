package com.easyapps.currencyConverter.core.common.textWrapper

import kotlinx.serialization.Serializable

@Serializable
sealed class TextWrapper {
    abstract fun unwrap(): String
}