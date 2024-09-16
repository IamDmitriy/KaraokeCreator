package com.easyapps.currencyConverter.data.repository.billing.model

data class BillingException(
    val billingResponseCode: Int? = null,
    override val message: String? = null
) : Throwable(message = message)