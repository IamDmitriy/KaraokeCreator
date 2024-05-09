package com.easyapps.currencyConverter.core.common.textWrapper

import kotlinx.serialization.Serializable

@Serializable
object EmptyTextWrapper : TextWrapper() {
    override fun unwrap(): String {
        return ""
    }
}
