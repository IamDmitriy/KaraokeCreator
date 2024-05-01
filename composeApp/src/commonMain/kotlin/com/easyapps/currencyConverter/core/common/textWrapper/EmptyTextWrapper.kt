package com.example.olimpcasino.core.ui.textWrapper

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

object EmptyTextWrapper : TextWrapper {
    override fun unwrap(): String {
        return ""
    }
}
