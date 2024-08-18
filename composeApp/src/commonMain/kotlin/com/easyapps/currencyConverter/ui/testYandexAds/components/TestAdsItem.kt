package com.easyapps.currencyConverter.ui.testYandexAds.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.ui.list.BaseListCallback
import com.easyapps.currencyConverter.core.ui.list.BaseListItem

data class TestAdsItem(
    override val itemId: Int,
) : BaseListItem() {

    @Composable
    override fun Component(callback: BaseListCallback?, modifier: Modifier) {
        Card(
            modifier = modifier
                .fillMaxWidth()
                .height(50.dp),
        ) {
            Text(
                modifier = Modifier
                    .fillMaxSize(),
                text = "test item with id = $itemId",
                textAlign = TextAlign.Center
            )
        }
    }
}