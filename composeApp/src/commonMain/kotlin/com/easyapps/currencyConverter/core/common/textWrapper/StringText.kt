package com.easyapps.currencyConverter.core.common.textWrapper

data class StringText(private val text: String) : TextWrapper {
    override fun unwrap(): String {
        return text
    }
}
