package com.easyapps.currencyConverter.ui.rates2.models

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

data class HeaderItemUIState(
    val textTW: TextWrapper
) : BaseRatesListItem() {
    override val id: Any = textTW
}