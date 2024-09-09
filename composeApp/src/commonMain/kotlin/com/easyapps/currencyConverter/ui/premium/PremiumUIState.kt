package com.easyapps.currencyConverter.ui.premium

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import com.easyapps.currencyConverter.core.ui.button.ButtonUIState
import com.easyapps.currencyConverter.core.ui.list.BaseListItem

data class PremiumUIState(
    val items: List<BaseListItem>,
    val monthly: PurchaseItemUIState?,
    val yearly: PurchaseItemUIState?,
    val always: PurchaseItemUIState?,
    val bottomButtonUIState: ButtonUIState
)

data class PurchaseItemUIState(
    val type: TextWrapper,
    val comment: TextWrapper,
    val price: TextWrapper,
    val pricePerMonth: TextWrapper?,
    val isSelected: Boolean
)
