package com.easyapps.currencyConverter.ui.test

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.easyapps.currencyConverter.ui.test.reorder.VerticalReorderList
import org.koin.compose.getKoin

const val NAVIGATION_DEBUG_TAG = "NAVIGATION_DEBUG_TAG"

@Composable
fun TestScreen() {

    val viewModel = getKoin().get<TestViewModel>()
    val uiState by viewModel.uiStateFlow.collectAsState()

    TestScreenContent(
        uiState = uiState
    )
}

@Composable
fun TestScreenContent(
    uiState: TestScreenUiState
) {
    // TestTransformText()
    //TestHorizontalDragText()
    //TestSwipeText()
    VerticalReorderList()
}


