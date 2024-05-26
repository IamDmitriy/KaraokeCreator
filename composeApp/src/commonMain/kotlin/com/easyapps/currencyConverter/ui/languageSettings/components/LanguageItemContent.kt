package com.easyapps.currencyConverter.ui.languageSettings.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.ui.languageSettings.LanguageScreenListener

@Composable
fun LanguageItemContent(
    uiState: LanguageItemUiState,
    listener: LanguageScreenListener?
) {

    Row(
        Modifier
            .fillMaxWidth()
            .clickable {
                listener?.selectLanguge(
                    code = uiState.language.code
                )
            }
    ) {

        Text(
            modifier = Modifier
                .weight(weight = 1f),
            text = uiState.language.code
        )

        if (uiState.isSelected) {
            Icon(
                imageVector = Icons.Default.Done,
                contentDescription = null
            )
        }


    }

}