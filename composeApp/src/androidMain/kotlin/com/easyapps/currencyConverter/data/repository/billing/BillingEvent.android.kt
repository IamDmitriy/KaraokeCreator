package com.easyapps.currencyConverter.data.repository.billing

import android.app.Activity
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.ProductRemote
import com.easyapps.currencyConverter.di.AndroidKoinHelper

actual class BillingEvent(
    private val productRemote: ProductRemote,
    private val offerToken: String?
) {

    fun launchBilling(
        activity: Activity
    ) {

        AndroidKoinHelper.getGoogleBillingRDS().launchBilling(
            activity = activity,
            productDetails = productRemote.sourceProductDetails,
            offerToken = offerToken
        )
    }

}