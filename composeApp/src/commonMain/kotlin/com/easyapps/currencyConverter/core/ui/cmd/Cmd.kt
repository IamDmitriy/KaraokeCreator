package com.easyapps.currencyConverter.core.ui.cmd

import androidx.compose.runtime.Composable

interface Cmd {
    @Composable
    fun execute()
}