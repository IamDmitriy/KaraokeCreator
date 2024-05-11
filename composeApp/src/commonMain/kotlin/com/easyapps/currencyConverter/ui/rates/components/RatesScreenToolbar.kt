package com.easyapps.currencyConverter.ui.rates.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import com.easyapps.currencyConverter.ui.theme.CustomTextSelectionColors
import com.easyapps.currencyConverter.ui.theme.ToolbarHeight
import com.easyapps.currencyConverter.ui.theme.textFieldColorsOnPrimary
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_search
import currencyconverter.composeapp.generated.resources.search
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource


@OptIn(ExperimentalResourceApi::class)
@Composable
fun RatesScreenToolbar(
    searchQuery: String = "",
    onNewSearchQuery: (query: String) -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(height = ToolbarHeight)
            .background(color = MaterialTheme.colors.primary)
    ) {
        CompositionLocalProvider(LocalTextSelectionColors provides CustomTextSelectionColors) {
            TextField(
                modifier = Modifier
                    .fillMaxWidth(),
                value = searchQuery,
                onValueChange = { onNewSearchQuery(it) },
                singleLine = true,
                textStyle = MaterialTheme.typography.body1,
                leadingIcon = {
                    Icon(
                        painter = painterResource(Res.drawable.ic_search),
                        contentDescription = null,
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotBlank()) {
                        IconButton(
                            onClick = {
                                onNewSearchQuery("")
                            }
                        ) {
                            Icon(
                                painter = rememberVectorPainter(
                                    image = Icons.Filled.Clear
                                ),
                                contentDescription = null,
                            )
                        }
                    }
                },
                colors = TextFieldDefaults.textFieldColorsOnPrimary(),
                placeholder = {
                    Text(
                        text = stringResource(Res.string.search)
                    )
                }
            )
        }
    }
}