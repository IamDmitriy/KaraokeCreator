package com.easyapps.currencyConverter.data.repository.billing

import android.app.Activity


actual interface BillingEvent {

    fun launchBilling(
        activity: Activity
    )
}