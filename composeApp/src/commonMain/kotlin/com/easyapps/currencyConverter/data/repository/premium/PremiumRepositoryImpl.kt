package com.easyapps.currencyConverter.data.repository.premium

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class PremiumRepositoryImpl : PremiumRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val isPremiumStateFlow: MutableStateFlow<Boolean> = MutableStateFlow(value = true)

    override val isPremium: Boolean
        get() = isPremiumStateFlow.value

    init {
        launch {
            delay(20_000)
            isPremiumStateFlow.value = false
        }
    }
}