package com.easyapps.currencyConverter.ui.themeSettings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.easyapps.currencyConverter.core.di.koinViewModel

@Composable
fun ThemeSettingsScreen() {

    val viewModel: ThemeSettingsViewModel = koinViewModel()

    ThemeSettingsScreenContent(
        uiState = viewModel.uiStateFlow.collectAsState().value,
        listener = viewModel
    )

}

@Composable
fun ThemeSettingsScreenContent(
    uiState: ThemeSettingsUIState,
    listener: ThemeSettingsScreenListener
) {

}