package com.easyapps.currencyConverter

import App
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.easyapps.currencyConverter.di.KoinHelper
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // TODO вынести в инит прилы андроида?
        val code = KoinHelper.getLanguageRepository().getCurLanguage().code
        if (Locale.getDefault().language.equals(other = code, ignoreCase = true)) {
            Locale.setDefault(Locale(code))
        }

        KoinHelper.getAdsRepository().touch()

        super.onCreate(savedInstanceState)

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}