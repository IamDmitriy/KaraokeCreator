package com.easyapps.currencyConverter.data.repository.billing

import android.content.Intent

interface AndroidBillingRepository : BillingRepository {
    fun onNewIntent(intent: Intent)
}

