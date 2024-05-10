package com.example.updaterandroidapp.ui.main

data class MainUiState(
    val state: String,
    val lastUpdateDateText: String,
    val buttonEnabled: Boolean,
    val buttonText: String,
    val nextUpdateDateText: String
) {
    companion object {
        val default = MainUiState(
            state = "Не создана",
            lastUpdateDateText = "unknown",
            nextUpdateDateText = "unknown",
            buttonEnabled = true,
            buttonText = "Создать и запустить"
        )
    }
}
