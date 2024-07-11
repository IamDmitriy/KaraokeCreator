package com.easyapps.currencyConverter.ui.rates.models

import com.easyapps.currencyConverter.core.common.textWrapper.EmptyTextWrapper
import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

data class RateItemUiState(
    val code: String,
    val nameTW: TextWrapper,
    val value: String,
    val rate: String,
    val isPinned: Boolean,
    val pinnedOrder: Int?
) : BaseListItem() {
    override val contentType: String = "RateItemUiState"
    override val id: String = code
}

val defaultRateItemUiState = RateItemUiState(
    code = "",
    value = "",
    nameTW = EmptyTextWrapper,
    rate = "",
    isPinned = false,
    pinnedOrder = null
)

data class HeaderItemUiState(
    val text: String
) : BaseListItem() {
    override val contentType: String = "HeaderItemUiState"
    override val id: String = text
}

abstract class BaseListItem {
    abstract val id: String
    abstract val contentType: String
}