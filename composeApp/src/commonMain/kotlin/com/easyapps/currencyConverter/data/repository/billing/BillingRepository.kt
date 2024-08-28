package com.easyapps.currencyConverter.data.repository.billing

import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.data.repository.billing.model.BillingData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

interface BillingRepository {
    val startBillingEvent: Flow<String>
    val billingDataResourceStateFlow: MutableStateFlow<Resource<BillingData>>
    fun setConnectionAndLoadData()
    fun launchBilling(productId: String)
}