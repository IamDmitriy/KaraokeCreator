package com.easyapps.updaterModule.remoteDataSource.ratesInterface.models

import kotlinx.serialization.Serializable

@Serializable
data class RateInfoRemote(
    val base: RateItemRemote,
    val lastUpdateMs: Long,
    val rateItemsRemote: List<RateItemRemote>
)