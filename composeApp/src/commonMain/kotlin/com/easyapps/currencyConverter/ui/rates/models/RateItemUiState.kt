package com.easyapps.currencyConverter.ui.rates.models

data class RateItemUiState(
    val code: String,
    val name: String,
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
    name = "",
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