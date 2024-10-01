package com.easyapps.currencyConverter.data.repository.billing

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.GoogleBillingRDS
import com.easyapps.currencyConverter.data.repository.billing.model.BillingData
import com.easyapps.currencyConverter.model.BILLING_DEBUG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlin.coroutines.CoroutineContext

class GoogleBillingRepositoryImpl(
    private val googleBillingRDS: GoogleBillingRDS,
) : BillingRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val billingEventFlow: Flow<BillingEvent> = googleBillingRDS.billingEventFlow

    override val billingDataResourceFlow: StateFlow<Resource<BillingData>> = googleBillingRDS
        .billingDataRemoteResourceStateFlow
        .map { billingDataRemoteResource ->
            log("billingDataRemoteResource = $billingDataRemoteResource", BILLING_DEBUG_TAG)
            billingDataRemoteResource.toBillingDataResource().apply {
                log("BillingDataResource = $this", BILLING_DEBUG_TAG)
            }
        }.stateIn(
            scope = this,
            started = SharingStarted.Eagerly,
            initialValue = Resource.init()
        )

    init {
        log(message = "GoogleBillingRepositoryImpl init", tag = BILLING_DEBUG_TAG)
        googleBillingRDS.start()
    }

    override fun buy(
        offerToken: String?,
        productId: String
    ) {
        googleBillingRDS.buy(
            productId = productId,
            offerToken = offerToken
        )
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

}