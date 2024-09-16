package com.easyapps.currencyConverter.data.repository.rates

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.resource.successData
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.ui.onFailureWithoutCancellationException
import com.easyapps.currencyConverter.data.localDataSource.rates.RatesLDS
import com.easyapps.currencyConverter.data.localDataSource.rates.models.RateSavableModel
import com.easyapps.currencyConverter.data.localDataSource.rates.models.staticModels
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.RatesRDS
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models.RateInfoRemote
import com.easyapps.currencyConverter.model.PREVIOUS_DEBUG_TAG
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
import kotlinx.datetime.Clock
import kotlin.coroutines.CoroutineContext

class RatesRepositoryImpl(
    private val ratesRDS: RatesRDS,
    private val ratesLDS: RatesLDS,
) : RatesRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    private val mapper = RatesInfoMapper()

    private val rateInfoRemoteFlow: MutableStateFlow<Resource<RateInfoRemote>> = MutableStateFlow(
        value = Resource.loading()
    )

    override val searchQueryFlow = MutableStateFlow(value = "")

    @Suppress("UNCHECKED_CAST")
    override val rateInfoResourceFlow: StateFlow<Resource<RatesInfoData>> = combine(
        rateInfoRemoteFlow,
        ratesLDS.rateSavableModelList,
        ratesLDS.cachedRateInfoRemoteFlow,
        ratesLDS.baseCurrencyCodeFlow,
        ratesLDS.baseCurrencyValueFlow,
        searchQueryFlow
    ) { array ->
        val rateInfoRemoteResource = array[0] as Resource<RateInfoRemote>
        val rateSavableModelList = array[1] as List<RateSavableModel>
        val cachedRateInfoRemote = array[2] as RateInfoRemote?
        val baseCurrencyCode = array[3] as String?
        val baseCurrencyValue = array[4] as Double?
        val searchQuery = array[5] as String

        log("RatesRepositoryImpl array baseCurrencyValue = $baseCurrencyValue", STORAGE_DEBUG_TAG)
        // Надо чтоб поле для инита точно загрузилось
        // поэтому на ui кидаем кэш без данных чтобы точно загурзилось
        baseCurrencyValue ?: return@combine Resource.loading<RatesInfoData>(data = null)

        val resource: Resource<RatesInfoData> = when (rateInfoRemoteResource.status) {
            ResourceStatus.ERROR -> Resource.error(
                throwable = rateInfoRemoteResource.requireError(),
                data = cachedRateInfoRemote?.let {
                    mapper.mapSuccessData(
                        baseCurrencyCode = baseCurrencyCode,
                        rateInfoRemote = it,
                        baseCurrencyValue = baseCurrencyValue,
                        searchQuery = searchQuery,
                        staticModels = staticModels,
                        rateSavableModelList = rateSavableModelList
                    )
                }
            )

            ResourceStatus.LOADING, ResourceStatus.INIT -> Resource.loading(
                data = cachedRateInfoRemote?.let {
                    mapper.mapSuccessData(
                        baseCurrencyCode = baseCurrencyCode,
                        rateInfoRemote = it,
                        baseCurrencyValue = baseCurrencyValue,
                        searchQuery = searchQuery,
                        staticModels = staticModels,
                        rateSavableModelList = rateSavableModelList
                    )
                }
            )

            ResourceStatus.SUCCESS -> {
                val rateInfoRemote = rateInfoRemoteResource.requireData()

                val successData = mapper.mapSuccessData(
                    baseCurrencyCode = baseCurrencyCode,
                    rateInfoRemote = rateInfoRemote,
                    baseCurrencyValue = baseCurrencyValue,
                    searchQuery = searchQuery,
                    staticModels = staticModels,
                    rateSavableModelList = rateSavableModelList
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
        ratesLDS.baseCurrencyCodeFlow.value.apply {
            log("baseCurrencyCode = $this", PREVIOUS_DEBUG_TAG)
        }?.let {
            ratesLDS.savePreviousCurrencyCode(
                currencyCode = it
            )
        }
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

    override fun setPreviousCurrency() {
        val previousCode = ratesLDS.previousBaseCurrencyCodeFlow.value.data.apply {
            log("previousCode = $this", PREVIOUS_DEBUG_TAG)
        } ?: return
        setBaseCurrencyCode(
            currencyCode = previousCode
        )
    }

    override fun hasData(): Boolean {
        return rateInfoResourceFlow.value.data != null
    }

    override fun loadData() {
        val cached = ratesLDS.cachedRateInfoRemoteFlow.value
        val lastRequestMs = cached?.lastRequestMs
        val nowMs = Clock.System.now().toEpochMilliseconds()
        val hourPassed = lastRequestMs?.let {
            (nowMs - lastRequestMs) > (60 * 60 * 1000)
        } ?: true

        if (!hourPassed && cached != null) {
            rateInfoRemoteFlow.value = Resource.success(cached)
            return
        }

        launch {
            runCatching {
                log("запрос")
                rateInfoRemoteFlow.emit(value = Resource.loading())
                ratesRDS.getRateInfo()
            }.onSuccess {
                log("onSuccess = $it")
                ratesLDS.saveRateInfoRemote(
                    rateInfoRemote = it
                )
                rateInfoRemoteFlow.emit(value = Resource.success(data = it))
            }.onFailureWithoutCancellationException {
                rateInfoRemoteFlow.emit(value = Resource.error(throwable = it))
                log(throwable = it)
            }
        }
    }

}