package com.example.updaterandroidapp.ui.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import org.koin.androidx.compose.koinViewModel

@Composable
fun MainScreen() {
    val viewModel: MainViewModel = koinViewModel()
    val uiState by viewModel.uiStateFlow.collectAsState()

    MainScreenContent(
        listener = viewModel,
        uiState = uiState
    )
}

@Composable
private fun MainScreenContent(
    listener: MainScreenListener,
    uiState: MainUiState
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Text(text = "Состояние: ${uiState.state}")
        Text(text = "Последнее обновление: ${uiState.lastUpdate}")
        Button(
            enabled = uiState.buttonEnabled,
            onClick = listener::onButtonClicked
        ) {
            Text(text = uiState.buttonText)
        }
    }

}


