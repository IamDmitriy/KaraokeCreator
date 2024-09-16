package com.easyapps.currencyConverter.data.repository.premium

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.data.localDataSource.premium.PremiumLDS
import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.data.repository.billing.model.BillingData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlin.coroutines.CoroutineContext

class PremiumRepositoryImpl(
    premiumLDS: PremiumLDS,
    billingRepository: BillingRepository
) : PremiumRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val isPremiumStateFlow: MutableStateFlow<Boolean> = MutableStateFlow(value = false)

    override val isPremium: Boolean
        get() = isPremiumStateFlow.value

    init {
        billingRepository.billingDataResourceFlow.onEach { resource: Resource<BillingData> ->
            val billingData = resource.data ?: return@onEach
            premiumLDS.isPremium = billingData.hasPremium
        }.launchIn(
            scope = this
        )
    }


}