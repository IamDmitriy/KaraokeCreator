package com.easyapps.currencyConverter.ui.main

import com.easyapps.currencyConverter.core.ui.list.BaseListItem

data class MainUIState(
    val bannerId: String?,
    val menuItems: List<BaseListItem>
)
