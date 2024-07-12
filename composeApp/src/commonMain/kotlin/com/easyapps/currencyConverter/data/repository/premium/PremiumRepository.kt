package com.easyapps.currencyConverter.data.repository.premium

import kotlinx.coroutines.flow.StateFlow

interface PremiumRepository {

    val isPremium: Boolean
    val isPremiumStateFlow: StateFlow<Boolean>

}