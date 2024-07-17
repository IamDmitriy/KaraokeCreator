package com.easyapps.currencyConverter.ui.languageSettings.components

import androidx.compose.foundation.clickable
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.ui.languageSettings.LanguageScreenListener
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_done
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun LanguageItemContent(
    uiState: LanguageItem,
    listener: LanguageScreenListener?
) {
    ListItem(
        modifier = Modifier
            .clickable {
                listener?.selectLanguge(code = uiState.language.code)
            },
        headlineContent = {
            Text(
                text = uiState.language.nativeName
            )
        },
        supportingContent = {
            Text(
                text = uiState.language.defaultName
            )
        },
        trailingContent = if (uiState.isSelected) {
            @Composable {
                Icon(
                    painter = painterResource(resource = Res.drawable.ic_done),
                    contentDescription = null
                )
            }
        } else null
    )
}