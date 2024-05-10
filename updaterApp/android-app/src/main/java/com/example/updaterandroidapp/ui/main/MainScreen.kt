package com.example.updaterandroidapp.ui.main

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.updaterandroidapp.core.utils.hasPermission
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

        val context = LocalContext.current
        val permissionPush = Manifest.permission.POST_NOTIFICATIONS

        var hasPushPermission by remember {
            mutableStateOf(
                context.hasPermission(permission = permissionPush)
            )
        }

        val launcher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission(),
            onResult = { granted ->
                hasPushPermission = granted
            }
        )

        if (!hasPushPermission) {
            Button(
                onClick = { launcher.launch(permissionPush) }
            ) {
                Text(text = "Разрешить пуши?")
            }
        }

        Text(text = "Состояние: ${uiState.state}")
        Text(text = "Последнее обновление: ${uiState.lastUpdateDateText}")
        Text(text = "Следующее обновление: ${uiState.nextUpdateDateText}")

        Button(
            enabled = uiState.buttonEnabled,
            onClick = listener::onButtonClicked
        ) {
            Text(text = uiState.buttonText)
        }
    }

}


