package com.easyapps.currencyConverter.ui.test

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlin.coroutines.CoroutineContext

class TestViewModel : TestScreenListener, CoroutineScope {
    override val coroutineContext: CoroutineContext = Dispatchers.Default + Job()

    private var count = 0
    private val testTimerFlow: Flow<String> = flow {
        while (true) {
            kotlinx.coroutines.delay(1000)
            val str = count.toString()
            count++
            emit(value = str)
        }
    }

    val uiStateFlow = testTimerFlow.map {
        TestScreenUiState(
            testText = it
        )
    }.stateIn(
        scope = this,
        started = SharingStarted.WhileSubscribed(),
        initialValue = defaultTestScreenUiState
    )


}
