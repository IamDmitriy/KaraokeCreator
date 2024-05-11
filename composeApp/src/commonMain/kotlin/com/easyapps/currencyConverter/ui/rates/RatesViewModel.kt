@file:OptIn(FlowPreview::class)

package com.easyapps.currencyConverter.ui.rates

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import com.easyapps.currencyConverter.model.REORDER_DEBUG_TAG
import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState
import com.easyapps.currencyConverter.ui.rates.models.RatesScreenUiState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import org.jetbrains.compose.resources.ExperimentalResourceApi
import kotlin.coroutines.CoroutineContext

@OptIn(ExperimentalCoroutinesApi::class, ExperimentalResourceApi::class)
class RatesViewModel(
    private val ratesRepository: RatesRepository
) : RatesScreenListener, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    private val mapper = RatesContentMapper()

    var baseCurrencyInputValue: String? by mutableStateOf(
        value = null
    )
    var searchQueryInputValue by mutableStateOf(value = "")

    val uiStateFlow: StateFlow<RatesScreenUiState> =
        ratesRepository.rateInfoResourceFlow.map { ratesInfoResource ->
            log(ratesInfoResource)

            when (ratesInfoResource.status) {
                ResourceStatus.ERROR -> {
                    // TODO на время тестов пусть будет ошибка, потом можно открывать экран
                    // может показывать какую то ошибку что там в фоне были проблемы с загрузкой
                    /*  if (ratesInfoResource.data == null) {
                          return@map RatesScreenUiState.Error(
                              errorText = (
                                      ratesInfoResource
                                          .error
                                          ?.message
                                          ?: "Unknown error"
                                      )
                          )
                      }*/
                    return@map RatesScreenUiState.Error(
                        errorText = (
                                ratesInfoResource
                                    .error
                                    ?.message
                                    ?: "Unknown error"
                                )
                    )

                }

                ResourceStatus.LOADING -> {
                    if (ratesInfoResource.data == null) {
                        return@map RatesScreenUiState.Loading
                    }
                }

                ResourceStatus.SUCCESS -> Unit
            }

            val data = ratesInfoResource.data
            return@map if (data != null) {
                val successData = mapper.mapSuccess(
                    ratesInfoData = data
                )

                // Запускаем флоу на обсёрф
                if (baseCurrencyInputValue == null) {
                    newBaseCurrencyValue(
                        newValue = successData.baseRateItemUiState.value.takeIf {
                            it != "0"
                        } ?: ""
                    )
                    val mainCoroutineScope = CoroutineScope(
                        context = Dispatchers.Main + Job()
                    )

                    snapshotFlow {
                        baseCurrencyInputValue
                    }.debounce(200)
                        .mapLatest { value ->
                            if (ratesRepository.successRatesInfoData != null) {
                                val cleanValue = value
                                    ?.removeSuffix(".")
                                    ?.toDoubleOrNull()
                                    ?: 0.0
                                ratesRepository.newBaseCurrencyValue(
                                    newValue = cleanValue
                                )
                            }
                        }.launchIn(
                            scope = mainCoroutineScope
                        )
                }

                successData
            } else {
                RatesScreenUiState.Loading
            }
        }.stateIn(
            scope = this,
            started = SharingStarted.WhileSubscribed(),
            initialValue = RatesScreenUiState.Loading
        )

    init {
        loadData()

        val mainCoroutineScope = CoroutineScope(
            context = Dispatchers.Main + Job()
        )

        snapshotFlow {
            searchQueryInputValue
        }.debounce(200)
            .mapLatest {
                ratesRepository.newSearchQuery(newValue = it)
            }.launchIn(
                scope = mainCoroutineScope
            )

    }

    override fun newBaseCurrencyValue(newValue: String) {
        val oldValue = baseCurrencyInputValue ?: ""
        baseCurrencyInputValue = mapper.mapValidDecimalInputValue(
            newValue = newValue,
            oldValue = oldValue
        )
    }

    override fun onNewSearchQuery(query: String) {
        searchQueryInputValue = query
    }

    override fun selectNewBaseCurrency(rateItemUiState: RateItemUiState) {
        ratesRepository.setBaseCurrencyCode(currencyCode = rateItemUiState.code)
    }

    override fun onItemSwiped(rateItemUiState: RateItemUiState) {
        ratesRepository.pinCurrency(
            code = rateItemUiState.code
        )
    }

    override fun onItemReordered(startIndex: Int, endIndex: Int) {
        when (val uiState = uiStateFlow.value) {
            is RatesScreenUiState.Error,
            RatesScreenUiState.Loading -> Unit

            is RatesScreenUiState.Success -> {
                val endIndexFinal = if (endIndex > startIndex) {
                    // Двигаемся вниз
                    endIndex + 1
                } else {
                    endIndex
                }
                val item = uiState.listItems.getOrNull(startIndex) as? RateItemUiState ?: return
                val insteadOf = uiState.listItems.getOrNull(endIndexFinal) as? RateItemUiState
                log(
                    "ViewModel onItemReordered2 item =$item insteadOf = $insteadOf",
                    REORDER_DEBUG_TAG
                )

                ratesRepository.setOrder(
                    currencyCode = item.code,
                    insteadOfCode = insteadOf?.code
                )
            }
        }
    }

    private fun loadData() {
        ratesRepository.loadData()
    }

}