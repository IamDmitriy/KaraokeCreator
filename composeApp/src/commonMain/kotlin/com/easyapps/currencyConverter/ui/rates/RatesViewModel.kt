@file:OptIn(FlowPreview::class)

package com.easyapps.currencyConverter.ui.rates

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.repository.rates.CurrencyData
import com.easyapps.currencyConverter.data.repository.rates.RatesInfoData
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import com.easyapps.currencyConverter.model.REORDER_DEBUG_TAG
import com.easyapps.currencyConverter.ui.rates.models.BaseListItem
import com.easyapps.currencyConverter.ui.rates.models.HeaderItemUiState
import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState
import com.easyapps.currencyConverter.ui.rates.models.RatesScreenUiState
import com.ionspin.kotlin.bignum.decimal.RoundingMode
import com.ionspin.kotlin.bignum.decimal.toBigDecimal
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
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import kotlin.coroutines.CoroutineContext

@OptIn(ExperimentalCoroutinesApi::class)
class RatesViewModel(
    private val ratesRepository: RatesRepository
) : RatesScreenListener, CoroutineScope {

    companion object {
        private val decimalNumberRegExp = Regex("\\d+(\\.\\d{0,3})?")
    }

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    var baseCurrencyInputValue by mutableStateOf(
        value = ratesRepository
            .successRatesInfoData
            ?.baseCurrency
            ?.value
            ?.toString()
            ?: ""
    )
    var searchQueryInputValue by mutableStateOf(value = "")

    val uiStateFlow: StateFlow<RatesScreenUiState> =
        ratesRepository.rateInfoResourceFlow.map { ratesInfoResource ->
            log(ratesInfoResource)
            when (ratesInfoResource.status) {
                ResourceStatus.ERROR -> RatesScreenUiState.Error(
                    errorText = ratesInfoResource.error?.message ?: "Unknown error"
                )

                ResourceStatus.LOADING -> RatesScreenUiState.Loading
                ResourceStatus.SUCCESS -> mapSuccess(
                    ratesInfoData = ratesInfoResource.requireData()
                )
            }
        }.stateIn(
            scope = this,
            started = SharingStarted.WhileSubscribed(),
            initialValue = RatesScreenUiState.Loading
        )

    init {
        log("test log")
        loadData()
        val mainCoroutineScope = CoroutineScope(
            context = Dispatchers.Main + Job()
        )

        snapshotFlow {
            baseCurrencyInputValue
        }.debounce(200)
            .mapLatest {
                val cleanValue = it.removeSuffix(".").toDoubleOrNull() ?: 0.0
                ratesRepository.newBaseCurrencyValue(
                    newValue = cleanValue
                )
            }.launchIn(
                scope = mainCoroutineScope
            )

        snapshotFlow {
            searchQueryInputValue
        }.debounce(200)
            .mapLatest {
                ratesRepository.newSearchQuery(newValue = it)
            }.launchIn(
                scope = mainCoroutineScope
            )

        ratesRepository.rateInfoResourceFlow.onEach {
            if (it.status != ResourceStatus.LOADING) {
                baseCurrencyInputValue = ratesRepository
                    .successRatesInfoData
                    ?.baseCurrency
                    ?.value
                    ?.toString()
                    ?: ""
            }
        }.launchIn(this)

    }

    override fun newBaseCurrencyValue(newValue: String) {
        val oldValue = baseCurrencyInputValue
        baseCurrencyInputValue = getValidDecimalInputValue(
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

    override fun onItemReordered(rateItemUiState: RateItemUiState, insteadOf: RateItemUiState) {
        log("ViewModel onItemReordered", REORDER_DEBUG_TAG)
        ratesRepository.setOrder(
            currencyCode = rateItemUiState.code,
            insteadOfCode = insteadOf.code
        )
    }

    override fun onItemReordered2(startIndex: Int, endIndex: Int) {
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

    private fun mapSuccess(
        ratesInfoData: RatesInfoData
    ): RatesScreenUiState.Success {
        //Последнее обновление базы: 15.10.2023г
        // Источник данных о курсах валют: https://www.some.com/
        val instant = Instant.fromEpochMilliseconds(ratesInfoData.lastUpdateMs).toLocalDateTime(
            TimeZone.currentSystemDefault()
        )
        val format = LocalDateTime.Format {
            hour()
            char(':')
            minute()
            char(' ')
            dayOfMonth()
            char('.')
            monthNumber()
            char('.')
            year()
        }
        val dateText = instant.format(format)

        val lastUpdateText = "Последнее обновление базы:${dateText} "

        val sourceData = "Курсы валют, API: https://www.cbr-xml-daily.ru/"

        val x = ratesInfoData.currencies.groupBy { it.isPinned }
        val pinned = x[true]?.map { it.toUi() } ?: emptyList()
        val unpinned = x[false]?.map { it.toUi() } ?: emptyList()

        val hasPinned = pinned.isNotEmpty()

        val result = mutableListOf<BaseListItem>()

        if (hasPinned) {
            result.add(
                HeaderItemUiState(
                    text = "Закреплённые"
                )
            )
            result.addAll(pinned)
        }

        result.add(
            HeaderItemUiState(
                text = "Все валюты"
            )
        )
        result.addAll(unpinned)

        return RatesScreenUiState.Success(
            listItems = result,
            baseRateItemUiState = ratesInfoData.baseCurrency.toUi(),
            infoText = "$lastUpdateText\n$sourceData"
        )
    }

    private fun Double.toUi(): String {
        return toBigDecimal().roundToDigitPositionAfterDecimalPoint(
            digitPosition = 2,
            roundingMode = RoundingMode.ROUND_HALF_CEILING
        ).toPlainString()
    }

    private fun CurrencyData.toUi(): RateItemUiState {
        return RateItemUiState(
            code = code,
            name = nameTW.unwrap(),
            value = value.toUi(),
            rate = rate.toUi(),
            isPinned = isPinned,
            pinnedOrder = if (isPinned) order else null
        )
    }

    private fun getValidDecimalInputValue(
        newValue: String,
        oldValue: String
    ): String {
        if (newValue.isBlank()) return ""

        val maybeDecimal = decimalNumberRegExp.matches(newValue)
        if (maybeDecimal) {
            return newValue
        }

        return oldValue
    }

}