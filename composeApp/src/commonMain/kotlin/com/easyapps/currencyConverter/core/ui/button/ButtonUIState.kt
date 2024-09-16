package com.easyapps.currencyConverter.core.ui.button

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

data class ButtonUIState(
    val isLoading: Boolean,
    val enabled: Boolean = !isLoading,
    val textTW: TextWrapper? = null
) {
    companion object {
        val default = ButtonUIState(
            isLoading = false,
            enabled = true
        )
    }
}