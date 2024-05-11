package com.easyapps.currencyConverter.data.repository.rates

import com.easyapps.currencyConverter.core.common.textWrapper.EmptyTextWrapper
import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

data class RateItem(
    val code: String,
    val rate: Double,
    val order: Int,
    val value: Double,
    val nameTW: TextWrapper,
    val isPinned: Boolean
) {
    companion object {
        val default = RateItem(
            code = "UNKNOWN",
            rate = 0.0,
            order = 0,
            value = 0.0,
            nameTW = EmptyTextWrapper,
            isPinned = false
        )
    }
}