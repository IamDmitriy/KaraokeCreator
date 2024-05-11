package com.easyapps.currencyConverter.data.localDataSource.rates.models

import kotlinx.serialization.Serializable

@Serializable
data class RateSavableModel(
    val code: String,
    val isPinned: Boolean,
    val pinnedOrder: Int
)