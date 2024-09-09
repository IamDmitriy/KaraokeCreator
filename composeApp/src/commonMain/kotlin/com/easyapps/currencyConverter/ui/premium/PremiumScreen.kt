package com.easyapps.currencyConverter.ui.premium

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.ui.button.BaseTextButton
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn

@Composable
fun PremiumScreen(modifier: Modifier = Modifier) {

}

@Composable
fun PremiumScreenContent(
    modifier: Modifier = Modifier,
    uiState: PremiumUIState,
    listener: PremiumListener
) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {

        BaseLazyColumn(
            modifier = Modifier,
            items = uiState.items
        )
        // TODO тень

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            val buttonUIState = uiState.bottomButtonUIState
            BaseTextButton(
                onClick = listener::onBottomButtonClicked,
                modifier = Modifier.fillMaxWidth(),
                content = {
                    AnimatedContent(
                        targetState = buttonUIState.isLoading
                    ) { isLoading ->
                        if (isLoading) {
                            Text(text = buttonUIState.textTW?.unwrap())
                        }

                    }
                    if (uiState.bottomButtonUIState) {

                    } else {

                    }
                }
            )

            Button(

            )

        }

    }
}

