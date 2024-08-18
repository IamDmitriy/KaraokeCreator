package com.easyapps.currencyConverter.ui.testYandexAds

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.ui.theme.SpaceNormal

@Composable
fun TestYandexAdsScreen(modifier: Modifier) {
    val viewModel = koinViewModel<TestYandexAdsViewModel>()

    TestYandexAdsScreenContent(
        modifier = modifier,
        uiState = viewModel.uiStateFlow.collectAsState().value
    )
}

@Composable
fun TestYandexAdsScreenContent(
    uiState: TestYandexAdsUIState,
    modifier: Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(all = SpaceNormal)
    ) {
        Text(
            modifier = Modifier
                .fillMaxWidth(),
            text = "isAdsAvailable = ${uiState.isAdsAvailable}"
        )

        var pxSize by remember { mutableStateOf(value = "") }
        Text("pxSize = $pxSize")

        Box(
            modifier = Modifier
                .height(50.dp)
                .width(200.dp)
                .background(color = Color.Green)
        ) {
            Canvas(
                Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
            ) {
                pxSize = this.size.toString()
            }

        }

        val density = LocalDensity.current
        var widthDp: Dp? by remember {
            mutableStateOf(null)
        }
        val maxHeight = 600.dp

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(maxHeight)
                .padding(horizontal = SpaceNormal)
                .background(color = Color.Red)
                .onSizeChanged {
                    widthDp = with(density) {
                        it.width.toDp()
                    }
                }
        ) {
            val curWidthDp = widthDp ?: return

            YandexInlineBanner(
                modifier = Modifier.fillMaxWidth(),
                adUnitId = "demo-banner-yandex",//"R-M-11600573-1",
                maxHeightDp = 50.dp,
                widthDp = 200.dp,
                inLazyList = false
            )
        }

    }
}

@Composable
expect fun YandexInlineBanner(
    modifier: Modifier,
    adUnitId: String,
    maxHeightDp: Dp,
    widthDp: Dp,
    inLazyList: Boolean
)

