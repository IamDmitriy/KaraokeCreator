package com.easyapps.currencyConverter.data.repository.rates

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.resource.successData
import com.easyapps.currencyConverter.core.common.textWrapper.toTextWrapper
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.ui.onFailureWithoutCancellationException
import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDS
import com.easyapps.currencyConverter.data.localDataSource.rates.models.CurrencyLocal
import com.easyapps.currencyConverter.data.remoteDataSource.rates.RatesRDS
import com.easyapps.currencyConverter.data.remoteDataSource.rates.models.DEFAULT_CURRENCY_CODE
import com.easyapps.currencyConverter.data.remoteDataSource.rates.models.RateInfoRemote
import com.easyapps.currencyConverter.model.REORDER_DEBUG_TAG
import com.easyapps.currencyConverter.model.STORAGE_DEBUG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class RatesRepositoryImpl(
    private val ratesRDS: RatesRDS,
    private val ratesLDS: RatesLDS,
) : RatesRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    private val rateInfoRemoteFlow: MutableStateFlow<Resource<RateInfoRemote>> = MutableStateFlow(
        value = Resource.loading()
    )

    private val searchQueryFlow = MutableStateFlow(value = "")

    @Suppress("UNCHECKED_CAST")
    override val rateInfoResourceFlow: StateFlow<Resource<RatesInfoData>> = combine(
        rateInfoRemoteFlow,
        ratesLDS.localCurrenciesFlow,
        ratesLDS.cachedRateInfoRemoteFlow,
        ratesLDS.baseCurrencyCodeFlow,
        ratesLDS.baseCurrencyValueFlow,
        searchQueryFlow
    ) { array ->
        val rateInfoRemoteResource = array[0] as Resource<RateInfoRemote>
        val localCurrencies = array[1] as List<CurrencyLocal>
        val cachedRateInfoRemote = array[2] as RateInfoRemote?
        val baseCurrencyCode = array[3] as String?
        val baseCurrencyValue = array[4] as Double?
        val searchQuery = array[5] as String

        log("RatesRepositoryImpl array baseCurrencyValue = $baseCurrencyValue", STORAGE_DEBUG_TAG)
        baseCurrencyValue ?: return@combine Resource.loading<RatesInfoData>(data = null)

        val resource: Resource<RatesInfoData> = when (rateInfoRemoteResource.status) {
            ResourceStatus.ERROR -> Resource.error(
                throwable = rateInfoRemoteResource.requireError(),
                data = cachedRateInfoRemote?.let {
                    mapSuccessData(
                        localCurrencies = localCurrencies,
                        baseCurrencyCode = baseCurrencyCode,
                        rateInfoRemote = it,
                        baseCurrencyValue = baseCurrencyValue,
                        searchQuery = searchQuery
                    )
                }
            )

            ResourceStatus.LOADING -> Resource.loading(
                data = cachedRateInfoRemote?.let {
                    mapSuccessData(
                        localCurrencies = localCurrencies,
                        baseCurrencyCode = baseCurrencyCode,
                        rateInfoRemote = it,
                        baseCurrencyValue = baseCurrencyValue,
                        searchQuery = searchQuery
                    )
                }
            )

            ResourceStatus.SUCCESS -> {
                val rateInfoRemote = rateInfoRemoteResource.requireData()

                val successData = mapSuccessData(
                    localCurrencies = localCurrencies,
                    baseCurrencyCode = baseCurrencyCode,
                    rateInfoRemote = rateInfoRemote,
                    baseCurrencyValue = baseCurrencyValue,
                    searchQuery = searchQuery
                )

                Resource.success(
                    data = successData
                )
            }
        }

        resource
    }.stateIn(
        scope = this,
        started = SharingStarted.WhileSubscribed(),
        initialValue = Resource.loading()
    )

    override val successRatesInfoData: RatesInfoData?
        get() = rateInfoResourceFlow.successData

    override fun setOrder(currencyCode: String, newOrder: Int) {
        ratesLDS.setNewPinedOrder(
            code = currencyCode,
            newOrder = newOrder
        )
    }

    override fun setOrder(
        currencyCode: String,
        insteadOfCode: String?
    ) {
        log("repository setOrder", REORDER_DEBUG_TAG)
        ratesLDS.setNewPinedOrder(
            code = currencyCode,
            insteadOfCode = insteadOfCode
        )
    }

    override fun setBaseCurrencyCode(currencyCode: String) {
        ratesLDS.saveBaseCurrencyCode(code = currencyCode)
    }

    override fun newBaseCurrencyValue(newValue: Double) {
        ratesLDS.newBaseCurrencyValue(newValue = newValue)
    }

    override fun newSearchQuery(newValue: String) {
        searchQueryFlow.value = newValue
    }

    override fun pinCurrency(code: String) {
        ratesLDS.switchPinCurrency(code = code)
    }

    override fun loadData() {
        launch {
            runCatching {
                log("запрос")
                rateInfoRemoteFlow.emit(value = Resource.loading())
                ratesRDS.getCurrencyInfo()
            }.onSuccess {
                log("onSuccess = $it")
                rateInfoRemoteFlow.emit(value = Resource.success(data = it))
                ratesLDS.saveRateInfoRemote(
                    rateInfoRemote = it
                )
            }.onFailureWithoutCancellationException {
                rateInfoRemoteFlow.emit(value = Resource.error(throwable = it))
                log(it)
            }
        }
    }

    private fun mapSuccessData(
        localCurrencies: List<CurrencyLocal>,
        rateInfoRemote: RateInfoRemote,
        baseCurrencyCode: String?,
        baseCurrencyValue: Double,
        searchQuery: String
    ): RatesInfoData {
        val hasSearchQuery = searchQuery.isNotBlank()

        val withSort = mutableListOf<CurrencyData>()
        val withoutSort = mutableListOf<CurrencyData>()

        var index = rateInfoRemote.rateItemsRemote.size

        rateInfoRemote.rateItemsRemote.forEach { rate ->
            val currencyCode = rate.code

            val localCurrency = localCurrencies.find {
                it.code.equals(other = currencyCode, ignoreCase = true)
            }

            val hasSort = localCurrency?.order
            val rateValue = rate.value
            if (hasSort != null) {
                withSort.add(
                    CurrencyData(
                        code = currencyCode,
                        rate = rateValue,
                        order = localCurrency.order,
                        nameTW = localCurrency.nameTW ?: rate.name.toTextWrapper(),
                        value = rateValue,
                        isPinned = localCurrency.isPinned
                    )
                )
            } else {
                withoutSort.add(
                    CurrencyData(
                        code = currencyCode,
                        rate = rateValue,
                        order = index++,
                        nameTW = localCurrency?.nameTW ?: rate.name.toTextWrapper(),
                        value = rateValue,
                        isPinned = false
                    )
                )
            }
        }

        val currencies = (withSort + withoutSort).sortedBy {
            it.order
        }.toMutableList()

        var baseCurrency = currencies.find {
            it.code.equals(
                other = baseCurrencyCode ?: DEFAULT_CURRENCY_CODE,
                ignoreCase = true
            )
        }!!
        currencies.remove(baseCurrency)

        val baseCurrencySelectedAlready = baseCurrency.rate == 1.0

        var result = if (baseCurrencySelectedAlready) {
            // Значит выбранная валюта уже базовая
            currencies.map {
                it.copy(
                    value = it.rate * baseCurrencyValue
                )
            }
        } else {
            currencies.map {
                val newRate = it.rate / baseCurrency.rate
                it.copy(
                    rate = newRate,
                    value = newRate * baseCurrencyValue
                )
            }
        }

        if (!baseCurrencySelectedAlready) {
            baseCurrency = baseCurrency.copy(rate = 1.0)
        }

        baseCurrency = baseCurrency.copy(
            value = baseCurrencyValue
        )

        if (hasSearchQuery) {
            result = result.filter {
                it.code.contains(other = searchQuery, ignoreCase = true)
                        || it.nameTW.unwrap().contains(other = searchQuery, ignoreCase = true)
            }
        }

        return RatesInfoData(
            lastUpdateMs = rateInfoRemote.lastUpdateMS,
            currencies = result,
            baseCurrency = baseCurrency
        )
    }

}