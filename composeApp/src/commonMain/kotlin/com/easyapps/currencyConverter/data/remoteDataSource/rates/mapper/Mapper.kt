package com.easyapps.currencyConverter.data.remoteDataSource.rates.mapper

import kotlinx.datetime.Instant
import com.easyapps.currencyConverter.data.remoteDataSource.rates.dto.RateInfoResponse
import com.easyapps.currencyConverter.data.remoteDataSource.rates.dto.RateItemResponse
import com.easyapps.currencyConverter.data.remoteDataSource.rates.models.RateInfoRemote
import com.easyapps.currencyConverter.data.remoteDataSource.rates.models.RateItemRemote
import com.easyapps.currencyConverter.data.remoteDataSource.rates.models.defaultRateItemRemote

fun RateInfoResponse.toRemote(): RateInfoRemote {
    return RateInfoRemote(
        lastUpdateMS = Instant.parse(this.lastUpdateDatabase).toEpochMilliseconds(),
        rateItemsRemote = this.rates.map {
            mapRateItem(
                currencyCode = it.key,
                rateItemResponse = it.value
            )
        } + defaultRateItemRemote
    )
}

fun mapRateItem(
    currencyCode: String,
    rateItemResponse: RateItemResponse
): RateItemRemote {
    return RateItemRemote(
        code = currencyCode,
        name = rateItemResponse.name,
        value = rateItemResponse.rateValue
    )
}