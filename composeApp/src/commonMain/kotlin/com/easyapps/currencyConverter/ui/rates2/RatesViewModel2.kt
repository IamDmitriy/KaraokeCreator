package com.easyapps.currencyConverter.ui.rates2

import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.core.ui.textField.InputViewModel
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import com.easyapps.currencyConverter.model.REORDER_DEBUG_TAG
import com.easyapps.currencyConverter.ui.rates2.models.RateItemUIState
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn

class RatesViewModel2(
    private val ratesRepository: RatesRepository
) : BaseViewModel(), RatesScreenListener2 {

    val inputViewModel = InputViewModel(
        coroutineScope = viewModelScope,
        validation = { null }
    )

    private var inputValueWasSet = false

    private val mapper = RatesContentMapper2()

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val uiStateFlow: StateFlow<RatesUIState2> = ratesRepository
        .rateInfoResourceFlow
        .map { ratesInfoResource ->
            log(ratesInfoResource.toString())

            when (ratesInfoResource.status) {
                ResourceStatus.ERROR -> {
                    return@map RatesUIState2.Error(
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
                        return@map RatesUIState2.Loading
                    }
                }

                ResourceStatus.SUCCESS -> Unit
                ResourceStatus.INIT -> RatesUIState2.Loading // TODO check it
            }

            val data = ratesInfoResource.data
            return@map if (data != null) {
                val successData: RatesUIState2.Success = mapper.mapSuccess(
                    ratesInfoData = data
                )

                // Запускаем флоу на обсёрф
                if (!inputValueWasSet) {
                    inputValueWasSet = true
                    onCurrencyValueChange(
                        value = successData.baseRateItemUiState.value.takeIf {
                            it != "0"
                        } ?: ""
                    )

                    inputViewModel.uiStateFlow.map {
                        it.value
                    }.debounce(200)
                        .mapLatest { value ->
                            if (ratesRepository.successRatesInfoData != null) {
                                val cleanValue = value
                                    .removeSuffix(".")
                                    .toDoubleOrNull()
                                    ?: 0.0
                                ratesRepository.newBaseCurrencyValue(
                                    newValue = cleanValue
                                )
                            }
                        }.launchIn(
                            scope = viewModelScope
                        )
                }

                successData
            } else {
                RatesUIState2.Loading
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = RatesUIState2.default
        )

    override fun onPreviousClicked() {
        ratesRepository.setPreviousCurrency()
    }

    override fun onCurrencyValueChange(value: String) {
        val oldValue = inputViewModel.getValue()
        val formattedValue = mapper.mapValidDecimalInputValue(
            newValue = value,
            oldValue = oldValue
        )
        inputViewModel.onValueChanged(
            newValue = formattedValue
        )
    }

    override fun selectNewBaseCurrency(rateItemUIState: RateItemUIState) {
        ratesRepository.setBaseCurrencyCode(currencyCode = rateItemUIState.code)
    }

    override fun onItemSwiped(rateItemUIState: RateItemUIState) {
        ratesRepository.pinCurrency(
            code = rateItemUIState.code
        )
    }

    override fun onItemReordered(startIndex: Int, endIndex: Int) {
        when (val uiState = uiStateFlow.value) {
            is RatesUIState2.Error,
            RatesUIState2.Loading -> Unit

            is RatesUIState2.Success -> {
                val endIndexFinal = if (endIndex > startIndex) {
                    // Двигаемся вниз
                    endIndex + 1
                } else {
                    endIndex
                }
                val item = uiState.listItems.getOrNull(startIndex) as? RateItemUIState ?: return
                val insteadOf = uiState.listItems.getOrNull(endIndexFinal) as? RateItemUIState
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

}