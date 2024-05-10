package com.example.updaterandroidapp.ui.main

import android.app.Application
import android.content.SharedPreferences
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import com.example.updaterandroidapp.core.utils.Logger
import com.example.updaterandroidapp.models.WORKER_DEBUG_TAG
import com.example.updaterandroidapp.service.UpdateRatesWorker
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.util.concurrent.TimeUnit

class MainViewModel(
    private val application: Application,
    private val preferences: SharedPreferences
) : ViewModel(), MainScreenListener {

    companion object {
        private const val UNIQUE_TASK_NAME = "UpdateRatesTask"
    }

    private val workManager = WorkManager.getInstance(application)

    val uiStateFlow: StateFlow<MainUiState> =
        workManager.getWorkInfosForUniqueWorkFlow(UNIQUE_TASK_NAME).map { workInfos ->
            Logger.log("workInfos =$workInfos", WORKER_DEBUG_TAG)
            map(workInfos = workInfos)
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

        if (workInfo == null || workInfo.state.isFinished) {
            val myWorkRequest = PeriodicWorkRequest.Builder(
                workerClass = UpdateRatesWorker::class.java,
                repeatInterval = 2,
                repeatIntervalTimeUnit = TimeUnit.HOURS,
                flexInterval = 1,
                flexIntervalTimeUnit = TimeUnit.HOURS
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

}