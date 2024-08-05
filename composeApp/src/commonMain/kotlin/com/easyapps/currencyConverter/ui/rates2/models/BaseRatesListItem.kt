package com.easyapps.currencyConverter.ui.rates2.models

abstract class BaseRatesListItem {
    abstract val id: Any
    val contentType: String = this::class.simpleName.toString()
}