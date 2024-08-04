package com.easyapps.currencyConverter.data.localDataSource.rates

import com.easyapps.currencyConverter.core.data.resourceLDS.ResourceLDS
import com.easyapps.currencyConverter.data.localDataSource.rates.models.RateSavableModel
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models.RateInfoRemote
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface RatesLDS {
    val baseCurrencyCodeFlow: StateFlow<String?>
    val baseCurrencyValueFlow: Flow<Double?>
    val rateSavableModelList: Flow<List<RateSavableModel>>
    val cachedRateInfoRemoteFlow: StateFlow<RateInfoRemote?>
    val previousBaseCurrencyCodeFlow: StateFlow<ResourceLDS<String>>

    fun setNewPinedOrder(code: String, newOrder: Int)
    fun setNewPinedOrder(
        code: String,
        insteadOfCode: String?
    )

    fun saveBaseCurrencyCode(code: String)
    fun saveRateInfoRemote(rateInfoRemote: RateInfoRemote)
    fun newBaseCurrencyValue(newValue: Double)
    fun switchPinCurrency(code: String)
    fun savePreviousCurrencyCode(currencyCode: String)
}