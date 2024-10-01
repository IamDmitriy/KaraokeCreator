package com.easyapps.currencyConverter.data.repository.billing

import android.app.Activity
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.GoogleBillingRDS
import com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models.ProductRemote
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

data class GoogleBillingEvent(
    private val productRemote: ProductRemote,
    private val offerToken: String?
) : BillingEvent, KoinComponent {

    override fun launchBilling(
        activity: Activity
    ) {
        val googleBillingRDS: GoogleBillingRDS by inject()

        googleBillingRDS.launchBilling(
            activity = activity,
            productDetails = productRemote.sourceProductDetails,
            offerToken = offerToken
        )
    }

}