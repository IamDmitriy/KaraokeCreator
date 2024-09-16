package com.easyapps.currencyConverter.data.localDataSource.billing

import com.easyapps.currencyConverter.data.repository.billing.model.SubscriptionType

class BillingLDSImpl : BillingLDS {
    override var subscriptionType: SubscriptionType = SubscriptionType.NON
}