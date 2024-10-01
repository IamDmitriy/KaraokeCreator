package com.easyapps.currencyConverter.data.repository.billing

import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus.ERROR
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus.INIT
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus.LOADING
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus.SUCCESS
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.BillingDataRemote
import com.easyapps.currencyConverter.data.repository.billing.model.BillingData
import com.easyapps.currencyConverter.data.repository.billing.model.Subscription

fun Resource<BillingDataRemote>.toBillingDataResource(): Resource<BillingData> {
    val billingDataRemote = when (this.status) {
        ERROR -> return Resource.error(throwable = requireError())
        LOADING -> return Resource.loading()
        INIT -> return Resource.init()
        SUCCESS -> requireData()
    }

    return Resource.success(
        data = billingDataRemote.toBillingData()
    )
}

private val mockSubscription = Subscription(
    name = "mock",
    priceText = "mockPrice",
    bought = false,
    offerToken = null,
    productId = "temp"

)

fun BillingDataRemote.toBillingData(): BillingData {
    // TODO как только увижу реальные данные
    //  буду мапить

    return BillingData(
        always = mockSubscription,
        monthly = mockSubscription,
        yearly = mockSubscription
    )
}