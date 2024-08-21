package com.easyapps.currencyConverter.data.repository.ads

import kotlinx.coroutines.flow.StateFlow

interface AdsRepository {

    val mainBannerId: String?

    val isAvailableFlow: StateFlow<Boolean>

    fun touch()

}