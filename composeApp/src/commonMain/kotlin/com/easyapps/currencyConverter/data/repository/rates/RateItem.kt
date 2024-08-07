package com.easyapps.currencyConverter.data.repository.rates

data class RateItem(
    val code: String,
    val rate: Double,
    val order: Int,
    val value: Double,
    val nameLangMap: Map<String, String>,
    val isPinned: Boolean,
    val symbol: String?
) {
    companion object {
        val default = RateItem(
            code = "UNKNOWN",
            rate = 0.0,
            order = 0,
            value = 0.0,
            nameLangMap = emptyMap(),
            isPinned = false,
            symbol = null
        )
    }
}