package com.easyapps.currencyConverter.ui.ratesSearchBar

import com.easyapps.currencyConverter.core.ui.list.BaseListItem

data class RatesSearchBarUIState(
    val historyItems: List<BaseListItem>
) {

    companion object {
        val default = RatesSearchBarUIState(
            historyItems = emptyList()
        )
    }

}
