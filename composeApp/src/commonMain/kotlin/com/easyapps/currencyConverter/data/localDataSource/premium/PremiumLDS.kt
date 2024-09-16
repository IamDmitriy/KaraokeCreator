package com.easyapps.currencyConverter.data.localDataSource.premium

import kotlinx.coroutines.flow.StateFlow

interface PremiumLDS {

    var isPremium: Boolean
    val isPremiumStateFlow: StateFlow<Boolean>

}