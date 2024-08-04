package com.easyapps.currencyConverter.data.repository.rates

import com.easyapps.currencyConverter.core.common.resource.Resource
import kotlinx.coroutines.flow.StateFlow

// Репозиторий держит базовую инфу относитьельно одной ui модели
// Он кэширует данные и мапит их в ui модели и отдаёт сервису
interface RatesRepository {
    val successRatesInfoData: RatesInfoData?
    val rateInfoResourceFlow: StateFlow<Resource<RatesInfoData>>
    val searchQueryFlow: StateFlow<String>

    fun hasData(): Boolean
    fun loadData()
    fun setOrder(currencyCode: String, newOrder: Int)
    fun setOrder(currencyCode: String, insteadOfCode: String?)
    fun setBaseCurrencyCode(currencyCode: String)
    fun newBaseCurrencyValue(newValue: Double)
    fun newSearchQuery(newValue: String)
    fun pinCurrency(code: String)
    fun setPreviousCurrency()
}