package com.easyapps.updaterModule.remoteDataSource.firebase

import com.easyapps.updaterConsoleApp.remoteDataSource.firebase.RateInfoDto
import com.easyapps.updaterConsoleApp.remoteDataSource.firebase.RateItemDto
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