package com.easyapps.currencyConverter.core.ui.cmd

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

@Composable
actual fun ShareText(
    textWrapper: TextWrapper
) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, textWrapper.unwrap())
    }

    LocalContext.current.startActivity(
        Intent.createChooser(intent, "Share text via")
    )
}