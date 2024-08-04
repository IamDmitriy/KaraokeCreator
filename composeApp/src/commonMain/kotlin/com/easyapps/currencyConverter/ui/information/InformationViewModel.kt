package com.easyapps.currencyConverter.ui.information

import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.data.repository.remoteSettings.RemoteSettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class InformationViewModel(
    remoteSettingsRepository: RemoteSettingsRepository
) : BaseViewModel() {

    val uiStateFlow: StateFlow<InformationUIState> =
        remoteSettingsRepository.remoteSettingsFlow.map {
            it.informationSettings
        }.map {
            InformationUIState(
                informationSettings = it
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = InformationUIState(
                informationSettings = remoteSettingsRepository.remoteSettings.informationSettings
            )
        )

}