package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models

import com.easyapps.currencyConverter.core.common.models.TimeUnit

data class BillingPeriodRemote(
    val value: Int,
    val timeUnit: TimeUnit
)