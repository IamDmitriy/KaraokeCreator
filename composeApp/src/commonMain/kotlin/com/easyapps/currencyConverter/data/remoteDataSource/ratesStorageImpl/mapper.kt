package com.easyapps.currencyConverter.data.remoteDataSource.ratesStorageImpl

import com.easyapps.currencyConverter.core.common.textWrapper.LangMapTextWrapper
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models.RateInfoRemote
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models.RateItemRemote

fun RateInfoResponse.toRateInfoRemote(): RateInfoRemote {

    return RateInfoRemote(
        base = baseRateItem.toRateItemRemote(),
        lastUpdateMs = lastUpdateMs,
        rateItemsRemote = rateItems.map { it.toRateItemRemote() }
    )
}

fun RateItemResponse.toRateItemRemote(): RateItemRemote {
    return RateItemRemote(
        code = code,
        nameTW = nameLangMap?.let {
            LangMapTextWrapper(
                langMap = it
            )
        },
        value = value
    )
}