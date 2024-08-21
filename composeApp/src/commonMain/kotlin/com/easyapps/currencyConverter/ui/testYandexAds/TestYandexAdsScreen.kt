package com.easyapps.currencyConverter.ui.testYandexAds

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn
import com.easyapps.currencyConverter.data.repository.ads.AdsConstants
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalNormal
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
            .fillMaxSize()
            .padding(all = SpaceNormal)
            .background(color = Color.Green)
    ) {
        Text(
            modifier = Modifier
                .fillMaxWidth(),
            text = "isAdsAvailable = ${uiState.isAdsAvailable}"
        )

        Text(
            modifier = Modifier
                .fillMaxWidth(),
            text = "Баннер вне списка"
        )

        YandexInlineBanner(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    color = Color.Red
                ),
            adUnitId = AdsConstants.TEST_BANNER_ID,
            inLazyList = false
        )

        SpacerHorizontalNormal()

        BaseLazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.Blue),
            items = uiState.items
        )
    }
}

@Composable
expect fun YandexInlineBanner(
    modifier: Modifier,
    adUnitId: String,
    inLazyList: Boolean
)

@Composable
expect fun YandexStickyBanner(
    modifier: Modifier,
    adUnitId: String
)

