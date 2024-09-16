package com.easyapps.currencyConverter.core.ui

import androidx.lifecycle.ViewModel
import com.easyapps.currencyConverter.ui.error.ErrorUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

abstract class BaseViewModel : ViewModel() {

    private val _errorStateFlow = MutableStateFlow<ErrorUIState?>(value = null)
    val errorStateFlow: StateFlow<ErrorUIState?> = _errorStateFlow

    fun showError(errorUIState: ErrorUIState) {
        _errorStateFlow.value = errorUIState
    }

    fun onErrorHidden() {
        _errorStateFlow.value = null
    }

}