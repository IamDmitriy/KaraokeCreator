package com.easyapps.currencyConverter.data.localDataSource.rates

import com.easyapps.currencyConverter.data.localDataSource.rates.models.RateSavableModel
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models.RateInfoRemote
import kotlinx.coroutines.flow.Flow

interface RatesLDS {
    val baseCurrencyCodeFlow: Flow<String?>
    val baseCurrencyValueFlow: Flow<Double?>
    val rateSavableModelList: Flow<List<RateSavableModel>>
    val cachedRateInfoRemoteFlow: Flow<RateInfoRemote?>

    fun setNewPinedOrder(code: String, newOrder: Int)
    fun setNewPinedOrder(
        code: String,
        insteadOfCode: String?
    )

    fun saveBaseCurrencyCode(code: String)
    fun saveRateInfoRemote(rateInfoRemote: RateInfoRemote)
    fun newBaseCurrencyValue(newValue: Double)
    fun switchPinCurrency(code: String)
}