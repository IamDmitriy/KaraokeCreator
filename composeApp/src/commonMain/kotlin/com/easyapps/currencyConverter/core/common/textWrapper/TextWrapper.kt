package com.easyapps.currencyConverter.core.common.textWrapper

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable

@Serializable
sealed class TextWrapper {
    @Composable
    abstract fun unwrap(): String
}