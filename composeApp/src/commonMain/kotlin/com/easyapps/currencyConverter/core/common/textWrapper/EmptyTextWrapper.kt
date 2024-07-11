package com.easyapps.currencyConverter.core.common.textWrapper

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable

@Serializable
data object EmptyTextWrapper : TextWrapper() {

    @Composable
    override fun unwrap(): String {
        return ""
    }
}
