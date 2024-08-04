package com.easyapps.currencyConverter.core.ui.textField

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

data class InputUIState(
    val value: String,
    val isEnabled: Boolean,
    val errorTW: TextWrapper?
) {
    val isError = errorTW != null

    companion object {
        val default = InputUIState(
            value = "",
            isEnabled = true,
            errorTW = null
        )
    }
}