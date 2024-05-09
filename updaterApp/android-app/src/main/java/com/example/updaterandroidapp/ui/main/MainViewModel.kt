package com.example.updaterandroidapp.ui.main

import android.app.Application
import android.content.SharedPreferences
import androidx.core.content.edit
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequest
import androidx.work.PeriodicWorkRequest.Companion.MIN_PERIODIC_INTERVAL_MILLIS
import androidx.work.WorkInfo
import androidx.work.WorkManager
import com.example.updaterandroidapp.core.utils.Logger
import com.example.updaterandroidapp.models.WORKER_DEBUG_TAG
import com.example.updaterandroidapp.service.UpdateRatesWorker
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.util.UUID
import java.util.concurrent.TimeUnit

class MainViewModel(
    private val application: Application,
    private val preferences: SharedPreferences
) : ViewModel(), MainScreenListener {

    companion object {
        private const val UNIQUE_TASK_NAME = "UpdateRatesTask"

        private const val UUID_KEY = "update_rates_worker_uuid"
    }

    private val uuid = getUUID()

    private val workManager = WorkManager.getInstance(application)

    val uiStateFlow: StateFlow<MainUiState> =
        workManager.getWorkInfosForUniqueWorkFlow(UNIQUE_TASK_NAME).map { workInfos ->
            Logger.log("workInfos =$workInfos", WORKER_DEBUG_TAG)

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

            if (workInfo.state == WorkInfo.State.CANCELLED) {
                MainUiState(
                    state = stateText,
                    lastUpdate = "todo",
                    buttonEnabled = true,
                    buttonText = "Запустить задачу"
                )
            } else {
                MainUiState(
                    state = stateText,
                    lastUpdate = "todo",
                    buttonEnabled = true,
                    buttonText = "Удалить задачу"
                )
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = MainUiState.default
        )

    override fun onButtonClicked() {
        val workInfo = workManager
            .getWorkInfosForUniqueWork(UNIQUE_TASK_NAME)
            .get()
            .firstOrNull()

        if (workInfo == null || workInfo.state == WorkInfo.State.CANCELLED) {
            val myWorkRequest = PeriodicWorkRequest.Builder(
                workerClass = UpdateRatesWorker::class.java,
                repeatInterval = MIN_PERIODIC_INTERVAL_MILLIS,
                repeatIntervalTimeUnit = TimeUnit.MILLISECONDS
            ).build()

            workManager.enqueueUniquePeriodicWork(
                UNIQUE_TASK_NAME,
                ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE,
                myWorkRequest
            )
            return
        }

        workManager.cancelUniqueWork(UNIQUE_TASK_NAME)
    }

    private fun getUUID(): UUID {
        val fromPref = preferences.getString(UUID_KEY, null)
        if (fromPref != null) {
            return UUID.fromString(fromPref)
        }

        val newUUID = UUID.randomUUID()
        preferences.edit {
            this.putString(UUID_KEY, newUUID.toString())
        }
        return newUUID
    }

}