package com.easyapps.updaterModule.remoteDataSource.ratesCBRImpl.mapper

import com.easyapps.updaterModule.remoteDataSource.ratesCBRImpl.dto.RateInfoResponse
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateInfoRemote
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateItemRemote
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

fun RateInfoResponse.toRemote(): RateInfoRemote {
    val list = this.rates.jsonObject.entries.associate {
        it.key to it.value.jsonPrimitive.content
    }

    return RateInfoRemote(
        base = RateItemRemote(
            code = baseCurrencyCode,
            value = 1.0,
            nameLangMap = null
        ),
        rateItemsRemote = list.map {
            RateItemRemote(
                code = it.key,
                value = it.value.toDouble(),
                nameLangMap = null
            )
        },
        lastUpdateMs = lastUpdateSec * 1000
    )
}