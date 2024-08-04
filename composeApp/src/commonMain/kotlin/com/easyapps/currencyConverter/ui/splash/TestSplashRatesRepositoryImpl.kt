package com.easyapps.currencyConverter.ui.splash

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.data.repository.rates.RatesInfoData
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlin.coroutines.CoroutineContext

class TestSplashRatesRepositoryImpl : RatesRepository, CoroutineScope {
    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override val successRatesInfoData: RatesInfoData
        get() = TODO("Not yet implemented")

    override val rateInfoResourceFlow: MutableStateFlow<Resource<RatesInfoData>> =
        // MutableStateFlow(Resource.loading())
        MutableStateFlow(Resource.success(RatesInfoData.default))
    override val searchQueryFlow: StateFlow<String>
        get() = TODO("Not yet implemented")

    init {
        start()
    }

    private fun start() {
        /*     log("TestSplashRatesRepositoryImpl 0", SPLASH_SCREEN_DEBUG_TAG)
             launch {
                 log("TestSplashRatesRepositoryImpl 1", SPLASH_SCREEN_DEBUG_TAG)
                 delay(2000)
                 log("TestSplashRatesRepositoryImpl 2", SPLASH_SCREEN_DEBUG_TAG)
                 rateInfoResourceFlow.value = Resource.success(data = RatesInfoData.default)
             }*/
    }

    override fun hasData(): Boolean {
        TODO("Not yet implemented")
    }

    override fun loadData() {
        //TODO("Not yet implemented")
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

    override fun setPreviousCurrency() {
        TODO("Not yet implemented")
    }


}