package com.easyapps.currencyConverter.data.repository.billing

import android.content.Intent
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.data.repository.billing.model.BillingData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MockAndroidBillingRepositoryImpl : AndroidBillingRepository {

    override val billingEventFlow: Flow<BillingEvent> = MutableSharedFlow()

    override val billingDataResourceFlow: StateFlow<Resource<BillingData>> = MutableStateFlow(
        value = Resource.init()
    )

    override fun onNewIntent(intent: Intent) {
        return
    }

    override fun refresh() {
        return
    }

    override fun restore() {
        return
    }

    override fun cancel() {
        return
    }

    override fun buy(offerToken: String?, productId: String) {
        return
    }
}