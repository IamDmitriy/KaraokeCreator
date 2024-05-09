package com.example.updaterandroidapp.ui.main

data class MainUiState(
    val state: String,
    val lastUpdate: String,
    val buttonEnabled: Boolean,
    val buttonText: String
) {
    companion object {
        val default = MainUiState(
            state = "Не создана",
            lastUpdate = "unknown",
            buttonEnabled = true,
            buttonText = "Создать и запустить"
        )
    }
}
