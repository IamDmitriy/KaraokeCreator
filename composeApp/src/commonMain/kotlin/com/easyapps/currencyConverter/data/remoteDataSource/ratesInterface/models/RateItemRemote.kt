package com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import kotlinx.serialization.Serializable

@Serializable
data class RateItemRemote(
    val code: String,
    val value: Double,
    val nameTW: TextWrapper?
)