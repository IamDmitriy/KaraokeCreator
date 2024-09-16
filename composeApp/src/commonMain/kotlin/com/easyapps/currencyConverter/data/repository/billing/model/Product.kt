package com.easyapps.currencyConverter.data.repository.billing.model

import com.ionspin.kotlin.bignum.decimal.BigDecimal

data class Product(
    val id: String,
    val price: BigDecimal
)