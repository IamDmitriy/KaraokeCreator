package com.easyapps.currencyConverter.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.easyapps.currencyConverter.ui.splash.SystemUIConfig
import com.easyapps.currencyConverter.ui.theme.colors.LocalSystemUIController
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme

@Composable
fun MainScreen() {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
    ) { paddingValues ->

        LocalSystemUIController.current.setSystemUIConfig(
            systemUIConfig = SystemUIConfig(
                isLightContent = CustomTheme.colors.isDark,
                statusBarColor = MaterialTheme.colorScheme.primary,
                navigationBarColor = MaterialTheme.colorScheme.primary,
            )
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(color = Color.Red)
        ) {
            Text(
                text = "MainScreen"
            )
        }


    }
}