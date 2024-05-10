package com.example.updaterandroidapp.ui.main

import androidx.work.WorkInfo
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime

private val format = LocalDateTime.Format {
    hour()
    char(':')
    minute()
    char(' ')
    dayOfMonth()
    char('.')
    monthNumber()
    char('.')
    yearTwoDigits(1960)
}

fun map(workInfos: List<WorkInfo>): MainUiState {
    val workInfo = workInfos.firstOrNull()

    // Как я понимаю задача не создана
    if (workInfo == null) {
        return@map MainUiState.default
    }

    val stateText = when (workInfo.state) {
        WorkInfo.State.ENQUEUED -> "Работа добавлена в очередь и будет выполнена"
        WorkInfo.State.RUNNING -> "Работа выполняется в данный момент"
        WorkInfo.State.SUCCEEDED -> "Работа завершена успешно"
        WorkInfo.State.FAILED -> "Работа завершена с ошибкой"
        WorkInfo.State.BLOCKED -> "BLOCKED?"
        WorkInfo.State.CANCELLED -> "Работа была отменена"
    }

    val instant = Instant.fromEpochMilliseconds(
        workInfo.nextScheduleTimeMillis
    ).toLocalDateTime(
        TimeZone.currentSystemDefault()
    )

    val dateText = instant.format(format)

    return if (workInfo.state.isFinished) {
        MainUiState(
            state = stateText,
            lastUpdateDateText = "todo",
            buttonEnabled = true,
            buttonText = "Запустить задачу",
            nextUpdateDateText = dateText
        )
    } else {
        MainUiState(
            state = stateText,
            lastUpdateDateText = "todo",
            buttonEnabled = true,
            buttonText = "Удалить задачу",
            nextUpdateDateText = "unknown"
        )
    }
}