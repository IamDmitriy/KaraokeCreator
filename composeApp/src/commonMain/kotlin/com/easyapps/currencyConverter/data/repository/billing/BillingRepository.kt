package com.easyapps.currencyConverter.data.repository.billing

import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.data.repository.billing.models.BillingData
import kotlinx.coroutines.flow.StateFlow

interface BillingRepository {
    val billingDataResource: StateFlow<Resource<BillingData>>

    fun refresh()
    fun restore()
    fun cancel()
    fun buy(id: String)

}

