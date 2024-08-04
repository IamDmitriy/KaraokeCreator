package com.easyapps.currencyConverter.ui.ratesSearchBar

import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.core.ui.textField.InputViewModel
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RatesSearchBarViewModel(
    private val ratesRepository: RatesRepository
) : BaseViewModel(), RatesSearchBarListener {

    private val searchInputViewModel = InputViewModel(
        coroutineScope = viewModelScope,
        validation = { null }
    ).apply {
        onValueChanged(newValue = ratesRepository.searchQueryFlow.value)
    }

    val searchInputUIState = searchInputViewModel.uiState

    val uiStateFlow: StateFlow<RatesSearchBarUIState> = MutableStateFlow(
        value = RatesSearchBarUIState.default
    )

    override fun onSearchQueryChanged(value: String) {
        searchInputViewModel.onValueChanged(newValue = value)
        ratesRepository.newSearchQuery(newValue = value)
    }
}