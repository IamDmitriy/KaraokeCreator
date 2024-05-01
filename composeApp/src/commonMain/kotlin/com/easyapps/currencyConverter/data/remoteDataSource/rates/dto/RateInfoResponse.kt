package com.easyapps.currencyConverter.data.remoteDataSource.rates.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class RateInfoResponse(
    @SerialName("Date")
    val dateOfData: String, //2023-10-07T11:30:00+03:00
    @SerialName("Timestamp")
    val lastUpdateDatabase: String, //2023-10-06T20:00:00+03:00
    @SerialName("Valute")
    val rates: Map<String, RateItemResponse>
)

@Serializable
class RateItemResponse(
    @SerialName("CharCode")
    val code: String,
    @SerialName("Name")
    val name: String,
    @SerialName("Value")
    val rateValue: Double,
    @SerialName("Previous")
    val previousRateValue: Double
)


