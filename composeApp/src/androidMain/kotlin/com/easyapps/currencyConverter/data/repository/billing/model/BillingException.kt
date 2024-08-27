package com.notmind.easynotes.repository.billingRepository.model

class BillingException(
    val billingResponseCode: Int? = null,
    message: String? = null
) : Throwable(message = message)