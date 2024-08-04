package com.easyapps.currencyConverter.ui.main.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_menu
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalResourceApi::class)
@Composable
fun DefaultMainToolbar(
    text: String,
    onOpenMenuClicked: () -> Unit,
    scrollBehavior: TopAppBarScrollBehavior
) {
    CenterAlignedTopAppBar(
        modifier = Modifier
            .fillMaxWidth(),
        title = {
            Text(
                text = text,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            /*       AnimatedContent(
                       targetState = text
                   ) {
                       Text(
                           text = text,
                           maxLines = 1,
                           overflow = TextOverflow.Ellipsis
                       )
                   }*/
        },
        navigationIcon = {
            NavigationButton(
                onOpenMenuClicked
            )
        },
        scrollBehavior = scrollBehavior
    )
}

@Composable
@OptIn(ExperimentalResourceApi::class)
fun NavigationButton(
    onClicked: () -> Unit,
    iconRes: DrawableResource = Res.drawable.ic_menu
) {
    IconButton(
        onClick = onClicked
    ) {
        Icon(
            painter = painterResource(resource = iconRes),
            contentDescription = null
        )
    }
}