package com.easyapps.currencyConverter.core.ui.textField

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.snapshotFlow
import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import com.easyapps.currencyConverter.core.ui.update
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class InputViewModel(
    coroutineScope: CoroutineScope,
    private val validation: (text: String) -> TextWrapper?, //errorTW,
) {

    private val _uiState = mutableStateOf(value = InputUIState.default)
    val uiState: State<InputUIState> = _uiState

    val uiStateFlow: StateFlow<InputUIState> = snapshotFlow {
        uiState.value
    }.stateIn(
        scope = coroutineScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = InputUIState.default

    )

    fun onValueChanged(newValue: String) {
        _uiState.update {
            it.copy(
                value = newValue,
                errorTW = null
            )
        }
    }

    fun isValid(): Boolean {
        return getErrorIfNotValid() == null
    }

    fun showErrorIfNotValid(): Boolean {
        val result = validation(uiState.value.value)
        if (result != null) {
            _uiState.update {
                it.copy(
                    errorTW = result
                )
            }
        }

        return result == null
    }

    fun getErrorIfNotValid(): TextWrapper? {
        return validation(uiState.value.value)
    }

    fun getValue(): String {
        return uiState.value.value
    }

    fun setError(errorTW: TextWrapper) {
        _uiState.update {
            it.copy(errorTW = errorTW)
        }
    }

    fun setEnabled(enabled: Boolean) {
        _uiState.update {
            it.copy(isEnabled = enabled)
        }
    }

}