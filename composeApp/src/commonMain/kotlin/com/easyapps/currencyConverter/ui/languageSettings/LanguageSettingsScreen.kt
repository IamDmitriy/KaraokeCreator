package com.easyapps.currencyConverter.ui.languageSettings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.search
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.getKoin

@Composable
fun LanguageSettingsScreen() {
    val viewModel: LanguageSettingsViewModel = getKoin().get()
    val uiState by viewModel.uiStateFlow.collectAsState()

    LanguageSettingsScreenContent(
        uiState = uiState,
        listener = viewModel
    )
}

@OptIn(ExperimentalResourceApi::class)
@Composable
private fun LanguageSettingsScreenContent(
    uiState: LanguageSettingsUiState,
    listener: LanguageScreenListener
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Text(
            text = stringResource(Res.string.search)
        )

        BaseLazyColumn(
            modifier = Modifier
                .weight(1f),
            items = uiState.items,
            callback = listener,
            contentPadding = PaddingValues(all = SpaceSmall)
        )
    }


}