package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models

import com.easyapps.currencyConverter.data.repository.billing.model.BillingException

sealed interface BillingClientState {

    data object DISCONNECTED : BillingClientState

    data object CONNECTING : BillingClientState

    data object CONNECTED : BillingClientState

    data class ERROR(
        val billingException: BillingException
    ) : BillingClientState

}