package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling

import android.app.Activity
import com.android.billingclient.api.ProductDetails
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.BillingDataRemote
import com.easyapps.currencyConverter.data.repository.billing.BillingEvent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface GoogleBillingRDS {

    val billingEventFlow: Flow<BillingEvent>

    val billingDataRemoteResourceStateFlow: StateFlow<Resource<BillingDataRemote>>

    fun start()

    fun buy(
        productId: String,
        offerToken: String?
    )

    fun launchBilling(activity: Activity, productDetails: ProductDetails, offerToken: String?)
}