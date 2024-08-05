package com.easyapps.currencyConverter.ui.languageSettings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn
import com.easyapps.currencyConverter.ui.theme.SpaceSmall

@Composable
fun LanguageSettingsScreen(
    modifier: Modifier = Modifier
) {
    val viewModel: LanguageSettingsViewModel = koinViewModel()
    val uiState by viewModel.uiStateFlow.collectAsState()

    LanguageSettingsScreenContent(
        uiState = uiState,
        listener = viewModel,
        modifier = modifier
    )
}

@Composable
private fun LanguageSettingsScreenContent(
    modifier: Modifier,
    uiState: LanguageSettingsUIState,
    listener: LanguageScreenListener
) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        BaseLazyColumn(
            modifier = Modifier
                .weight(1f),
            items = uiState.items,
            callback = listener,
            contentPadding = PaddingValues(vertical = SpaceSmall),
            verticalArrangement = Arrangement.spacedBy(space = 0.dp)
        )
    }
}