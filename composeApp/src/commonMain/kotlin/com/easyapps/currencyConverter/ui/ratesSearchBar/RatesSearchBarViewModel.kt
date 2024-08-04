package com.easyapps.currencyConverter.ui.ratesSearchBar

import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.core.ui.textField.InputViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RatesSearchBarViewModel : BaseViewModel(), RatesSearchBarListener {

    private val searchInputViewModel = InputViewModel(
        coroutineScope = viewModelScope,
        validation = { null }
    )

    val searchInputUIState = searchInputViewModel.uiState

    val uiStateFlow: StateFlow<RatesSearchBarUIState> = MutableStateFlow(
        value = RatesSearchBarUIState.default
    )

    override fun onSearchQueryChanged(value: String) {
        searchInputViewModel.onValueChanged(newValue = value)
    }
}