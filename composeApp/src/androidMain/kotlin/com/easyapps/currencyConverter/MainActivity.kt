package com.easyapps.currencyConverter

import App
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.easyapps.currencyConverter.di.KoinHelper
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val code = KoinHelper.getLanguageRepository().getCurLanguage().code
        if (Locale.getDefault().language.equals(other = code, ignoreCase = true)) {
            Locale.setDefault(Locale(code))
        }

        super.onCreate(savedInstanceState)

        val statusBarLight = Color.TRANSPARENT
        val statusBarDark = Color.TRANSPARENT
        val navigationBarLight = Color.TRANSPARENT
        val navigationBarDark = Color.TRANSPARENT
        val isDarkMode = true

        enableEdgeToEdge(

        )

        /*        enableEdgeToEdge(
                    statusBarStyle = if (!isDarkMode) {
                        SystemBarStyle.light(
                            statusBarLight,
                            statusBarDark
                        )
                    } else {
                        SystemBarStyle.dark(
                            statusBarDark
                        )
                    },
                    navigationBarStyle = if(!isDarkMode){
                        SystemBarStyle.light(
                            navigationBarLight,
                            navigationBarDark
                        )
                    } else {
                        SystemBarStyle.dark(navigationBarDark)
                    }
                )*/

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