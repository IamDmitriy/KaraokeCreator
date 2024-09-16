package com.easyapps.currencyConverter.data.repository.billing

import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.data.repository.billing.model.BillingData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface BillingRepository {
    val billingEventFlow: Flow<BillingEvent>

    val billingDataResourceFlow: StateFlow<Resource<BillingData>>

    fun refresh()
    fun restore()
    fun cancel()
    fun buy(
        offerToken: String?,
        productId: String
    )
}

