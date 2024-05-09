package com.easyapps.currencyConverter.core.common.textWrapper

import kotlinx.serialization.Serializable

@Serializable
data class StringText(private val text: String) : TextWrapper() {
    override fun unwrap(): String {
        return text
    }
}
