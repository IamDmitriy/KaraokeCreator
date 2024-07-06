package com.easyapps.currencyConverter.ui.splash

import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.data.repository.rates.RatesInfoData
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TestSplashRatesRepositoryImpl : RatesRepository {
    override val successRatesInfoData: RatesInfoData
        get() = TODO("Not yet implemented")

    override val rateInfoResourceFlow: StateFlow<Resource<RatesInfoData>> =
        MutableStateFlow(Resource.success(RatesInfoData.default))

    override fun hasData(): Boolean {
        TODO("Not yet implemented")
    }

    override fun loadData() {
        TODO("Not yet implemented")
    }

    override fun setOrder(currencyCode: String, newOrder: Int) {
        TODO("Not yet implemented")
    }

    override fun setOrder(currencyCode: String, insteadOfCode: String?) {
        TODO("Not yet implemented")
    }

    override fun setBaseCurrencyCode(currencyCode: String) {
        TODO("Not yet implemented")
    }

    override fun newBaseCurrencyValue(newValue: Double) {
        TODO("Not yet implemented")
    }

    override fun newSearchQuery(newValue: String) {
        TODO("Not yet implemented")
    }

    override fun pinCurrency(code: String) {
        TODO("Not yet implemented")
    }
}