package com.easyapps.currencyConverter.data.repository.billing.model

class BillingException(
    val billingResponseCode: Int? = null,
    message: String? = null
) : Throwable(message = message)