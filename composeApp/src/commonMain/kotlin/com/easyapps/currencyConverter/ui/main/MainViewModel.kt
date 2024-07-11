package com.easyapps.currencyConverter.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.data.repository.appVersion.AppVersionRepository
import com.easyapps.currencyConverter.ui.main.components.menuItem.MenuItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import org.jetbrains.compose.resources.ExperimentalResourceApi

@OptIn(ExperimentalResourceApi::class)
class MainViewModel(
    private val appVersionRepository: AppVersionRepository
) : ViewModel(), MainListener {

    private val selectedRouteFlow: MutableStateFlow<String> =
        MutableStateFlow(RatesDestination.route)

    val uiStateFlow: StateFlow<MainUIState> = selectedRouteFlow.map { selectedRoute ->
        MainUIStateCreator.create(
            selectedRoute = selectedRoute,
            appVersion = appVersionRepository.appVersion
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = MainUIStateCreator.create(
            selectedRoute = selectedRouteFlow.value,
            appVersion = appVersionRepository.appVersion
        )
    )

    override fun onClicked(item: MenuItem) {
        TODO("Not yet implemented")
    }

}

