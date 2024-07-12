package com.easyapps.currencyConverter.data.repository.premium

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PremiumRepositoryImpl : PremiumRepository {

    override val isPremiumStateFlow: StateFlow<Boolean> = MutableStateFlow(value = true)

    override val isPremium: Boolean = isPremiumStateFlow.value
}