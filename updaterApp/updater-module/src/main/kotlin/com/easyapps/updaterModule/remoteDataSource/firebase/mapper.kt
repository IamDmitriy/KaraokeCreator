package com.easyapps.updaterModule.remoteDataSource.firebase

import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateInfoRemote
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateItemRemote

fun RateInfoRemote.toRateInfoDto(): RateInfoDto {
    return RateInfoDto(
        lastUpdateMs = lastUpdateMs,
        baseRateItem = base.toRateItemDto(),
        rateItems = this.rateItemsRemote.map { it.toRateItemDto() }
    )
}

fun RateItemRemote.toRateItemDto(): RateItemDto {
    return RateItemDto(
        code = code,
        value = value,
        nameLangMap = nameLangMap
    )
}