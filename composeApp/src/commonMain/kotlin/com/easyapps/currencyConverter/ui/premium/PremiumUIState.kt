package com.easyapps.currencyConverter.ui.premium

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import com.easyapps.currencyConverter.core.ui.button.ButtonUIState
import com.easyapps.currencyConverter.core.ui.list.BaseListItem
import com.easyapps.currencyConverter.ui.error.ErrorUIState

sealed interface PremiumUIState {

    enum class Type {
        LOADING,
        ERROR,
        SUCCESS
    }

    val type: Type

    data class Success(
        val items: List<BaseListItem>,
        val monthly: PurchaseItemUIState?,
        val yearly: PurchaseItemUIState?,
        val always: PurchaseItemUIState?,
        val bottomButtonUIState: ButtonUIState
    ) : PremiumUIState {
        override val type: Type = Type.SUCCESS
    }

    data object Loading : PremiumUIState {
        override val type: Type = Type.LOADING
    }

    data class Error(
        val errorUIState: ErrorUIState
    ) : PremiumUIState {
        override val type: Type = Type.ERROR
    }

}


data class PurchaseItemUIState(
    val id: String,
    val offerToken: String?,
    val type: TextWrapper,
    val comment: TextWrapper,
    val price: TextWrapper,
    val pricePerMonth: TextWrapper?,
    val isSelected: Boolean
)
