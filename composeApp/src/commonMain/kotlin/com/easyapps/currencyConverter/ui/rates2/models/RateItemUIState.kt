package com.easyapps.currencyConverter.ui.rates2.models

import com.easyapps.currencyConverter.core.common.textWrapper.EmptyTextWrapper
import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

data class RateItemUIState(
    val code: String,
    val nameTW: TextWrapper,
    val value: String,
    val rate: String,
    val isPinned: Boolean,
    val pinnedOrder: Int?,
    val symbol: String?
) : BaseRatesListItem() {

    companion object {
        val default = RateItemUIState(
            code = "",
            value = "",
            nameTW = EmptyTextWrapper,
            rate = "",
            symbol = null,
            isPinned = false,
            pinnedOrder = null
        )

    }

    override val id: Any = code
}