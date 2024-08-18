package com.easyapps.currencyConverter.data.repository.premium

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlin.coroutines.CoroutineContext

class PremiumRepositoryImpl : PremiumRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val isPremiumStateFlow: MutableStateFlow<Boolean> = MutableStateFlow(value = false)

    override val isPremium: Boolean
        get() = isPremiumStateFlow.value

    init {
        //TODO для тестов сброса премиума
        /*  launch {
              delay(20_000)
              isPremiumStateFlow.value = false
          }*/
    }
}