package com.easyapps.currencyConverter.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.data.repository.ads.AdsRepository
import com.easyapps.currencyConverter.data.repository.appVersion.AppVersionRepository
import com.easyapps.currencyConverter.ui.main.components.menuItem.MenuItem
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(
    private val adsRepository: AdsRepository,
    private val appVersionRepository: AppVersionRepository
) : ViewModel(), MainListener {

    private val selectedRouteFlow: MutableStateFlow<String> =
        MutableStateFlow(RatesDestination.route)

    private val _eventFlow = MutableSharedFlow<MainScreenEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    val uiStateFlow: StateFlow<MainUIState> = combine(
        flow = selectedRouteFlow,
        flow2 = adsRepository.isAvailableFlow
    ) { selectedRoute, _ ->
        MainUIStateCreator.create(
            bannerId = adsRepository.mainBannerId,
            selectedRoute = selectedRoute,
            appVersion = appVersionRepository.appVersion
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = MainUIStateCreator.create(
            bannerId = adsRepository.mainBannerId,
            appVersion = appVersionRepository.appVersion,
            selectedRoute = selectedRouteFlow.value,
        )
    )

    override fun onClicked(item: MenuItem) {
        viewModelScope.launch {
            _eventFlow.emit(item.menuItemEvent)
        }
    }

    override fun onRouteSelected(route: String) {
        selectedRouteFlow.value = route
        adsRepository.onMenuItemClicked()
    }

}

