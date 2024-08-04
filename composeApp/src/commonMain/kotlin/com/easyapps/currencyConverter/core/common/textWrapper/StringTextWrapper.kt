package com.easyapps.currencyConverter.core.common.textWrapper

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable

@Serializable
data class StringTextWrapper(private val text: String) : TextWrapper() {

    @Composable
    override fun unwrap(): String {
        return text
    }

}
