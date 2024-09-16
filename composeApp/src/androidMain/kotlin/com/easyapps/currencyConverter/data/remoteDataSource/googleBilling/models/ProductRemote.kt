package com.easyapps.currencyConverter.data.remoteDataSource.googleBilling.models

import com.android.billingclient.api.ProductDetails

sealed interface ProductRemote {

    val id: String
    val name: String
    val title: String
    val sourceProductDetails: ProductDetails

    data class InApp(
        override val id: String,
        override val name: String,
        override val title: String,
        override val sourceProductDetails: ProductDetails,
        val price: PriceRemote
    ) : ProductRemote

    data class Subscriptions(
        override val id: String,
        override val name: String,
        override val title: String,
        override val sourceProductDetails: ProductDetails,
        val subscriptions: List<SubscriptionRemote>?
    ) : ProductRemote

}

