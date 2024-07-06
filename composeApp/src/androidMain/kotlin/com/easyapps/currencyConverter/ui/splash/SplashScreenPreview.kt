package com.easyapps.currencyConverter.ui.splash

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.easyapps.currencyConverter.ui.theme.theme.MainThemeCompose

@Preview
@Composable
fun SplashScreenPreview() {
    MainThemeCompose(
        content = {
            SplashScreenContent(
                listener = SplashScreenListener.default,
                uiState = SplashUIState.default
            )
        },
    )
}
