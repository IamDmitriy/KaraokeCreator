package com.easyapps.updaterModule.remoteDataSource.rateCurrencyApiImpl.mapper

import com.easyapps.updaterModule.remoteDataSource.rateCurrencyApiImpl.dto.RateInfoResponse
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateInfoRemote
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateItemRemote
import kotlinx.datetime.Instant
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

fun RateInfoResponse.toRemote(): RateInfoRemote {
    val list = this.rates.jsonObject.entries.associate {
        it.key to it.value.jsonObject["value"]?.jsonPrimitive?.content
    }.filter { it.value != null }

    return RateInfoRemote(
        base = RateItemRemote(
            code = "USD",
            value = 1.0,
            nameLangMap = null
        ),
        rateItemsRemote = list.map {
            RateItemRemote(
                code = it.key,
                value = it.value!!.toDouble(),
                nameLangMap = null
            )
        },
        lastUpdateMs = Instant.parse(meta.lastUpdateDate).toEpochMilliseconds()
    )
}