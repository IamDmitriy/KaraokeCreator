package com.easyapps.currencyConverter.ui.premium

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import com.easyapps.currencyConverter.core.ui.button.ButtonUIState
import com.easyapps.currencyConverter.core.ui.list.BaseListItem
import com.easyapps.currencyConverter.ui.error.ErrorUIState

sealed interface PremiumUIState {
    data class Success(
        val items: List<BaseListItem>,
        val monthly: PurchaseItemUIState?,
        val yearly: PurchaseItemUIState?,
        val always: PurchaseItemUIState?,
        val bottomButtonUIState: ButtonUIState
    ) : PremiumUIState

    data object Loading : PremiumUIState

    data class Error(
        val errorUIState: ErrorUIState
    ) : PremiumUIState

}


data class PurchaseItemUIState(
    val id: String,
    val type: TextWrapper,
    val comment: TextWrapper,
    val price: TextWrapper,
    val pricePerMonth: TextWrapper?,
    val isSelected: Boolean
)
