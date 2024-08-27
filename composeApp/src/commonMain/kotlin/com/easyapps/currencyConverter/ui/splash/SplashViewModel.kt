package com.easyapps.currencyConverter.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.repository.app.AppRepository
import com.easyapps.currencyConverter.data.repository.appOpenAdd.AppOpenAdRepository
import com.easyapps.currencyConverter.data.repository.rates.RatesRepository
import com.easyapps.currencyConverter.data.repository.remoteSettings.RemoteSettingsRepository
import com.easyapps.currencyConverter.model.SPLASH_SCREEN_DEBUG_TAG
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class SplashViewModel(
    appRepository: AppRepository,
    ratesRepository: RatesRepository,
    remoteSettingsRepository: RemoteSettingsRepository,
    private val appOpenAdRepository: AppOpenAdRepository
) : ViewModel(), SplashScreenListener {

    internal enum class Phase(
        val nextAllowed: Boolean
    ) {
        START_WAITING_DATA(
            nextAllowed = true
        ),
        SHOWING_LABEL(
            nextAllowed = false
        ),
        INFINITE_CYCLE_PAUSE(
            nextAllowed = true
        ),
        INFINITE_CYCLE_ACTIVE(
            nextAllowed = false
        ),
    }

    private val _eventsStateFlow: MutableStateFlow<SplashScreenEvents?> = MutableStateFlow(null)
    val eventsFlow = _eventsStateFlow.asStateFlow()

    private val isFirstLaunch: Boolean = appRepository.isFirstLaunch.apply {
        log("isFirstLaunch = $this", SPLASH_SCREEN_DEBUG_TAG)
    }
    private var isCycleShown: Boolean = false

    private val remoteSettingsAllowed = remoteSettingsRepository.remoteSettingsResourceFlow.map {
        when (it.status) {
            ResourceStatus.LOADING,
            ResourceStatus.INIT -> false

            ResourceStatus.ERROR,
            ResourceStatus.SUCCESS -> true
        }
    }

    private val hasRatesDataFlow = ratesRepository.rateInfoResourceFlow.map {
        log("rateInfoResourceFlow it.status = ${it.status}", SPLASH_SCREEN_DEBUG_TAG)
        when (it.status) {
            ResourceStatus.ERROR,
            ResourceStatus.SUCCESS -> true

            ResourceStatus.LOADING,
            ResourceStatus.INIT -> it.data != null
        }
    }

    private var phaseStateFlow: MutableStateFlow<Phase> = MutableStateFlow(
        value = Phase.START_WAITING_DATA
    )

    val uiStateFlow = phaseStateFlow.map {
        when (it) {
            Phase.START_WAITING_DATA -> SplashUIState(
                isLabelVisible = false,
                isCircleRotated = false
            )

            Phase.SHOWING_LABEL -> SplashUIState(
                isLabelVisible = true,
                isCircleRotated = false
            )

            Phase.INFINITE_CYCLE_PAUSE -> SplashUIState(
                isLabelVisible = true,
                isCircleRotated = false
            )

            Phase.INFINITE_CYCLE_ACTIVE -> SplashUIState(
                isLabelVisible = true,
                isCircleRotated = true
            )
        }.apply {
            log(
                """
                uiState = $this
                phase = $it
            """.trimIndent(), SPLASH_SCREEN_DEBUG_TAG
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = SplashUIState.default
    )

    init {
        combine(
            flow = hasRatesDataFlow,
            flow2 = phaseStateFlow,
            flow3 = remoteSettingsAllowed,
            flow4 = appOpenAdRepository.needWaitAddLoadFlow
        ) { hasData, phase, remoteSettingsAllowed, needWaitAddLoadFlow ->
            // Есть данные и фаза позволяет пройти дальше
            log(
                "combine flow hasData = $hasData phase = $phase, remoteSettingsAllowed = $remoteSettingsAllowed",
                SPLASH_SCREEN_DEBUG_TAG
            )
            if (hasData && phase.nextAllowed && remoteSettingsAllowed && !needWaitAddLoadFlow) {
                // Если первый запуск, проверим был ли показан хоть один цикл
                if (isFirstLaunch) {
                    if (isCycleShown) {
                        onSuccess()
                    }
                } else {
                    onSuccess()
                }
            }
        }.launchIn(
            scope = viewModelScope
        )

        ratesRepository.loadData()
        remoteSettingsRepository.update()

        start()

        eventsFlow.onEach {
            when (it) {
                SplashScreenEvents.OnSuccess -> {
                    log("send OnSuccess event", SPLASH_SCREEN_DEBUG_TAG)
                    appOpenAdRepository.onSplashSuccess()
                }

                null -> return@onEach
            }
        }.launchIn(scope = viewModelScope)
    }

    private fun onSuccess() {
        _eventsStateFlow.value = SplashScreenEvents.OnSuccess
    }

    override fun onPhaseSuccess() {
        log("phaseStateFlow.value = ${phaseStateFlow.value}", SPLASH_SCREEN_DEBUG_TAG)
        when (phaseStateFlow.value) {
            Phase.START_WAITING_DATA -> {
                phaseStateFlow.value = Phase.SHOWING_LABEL
            }

            Phase.SHOWING_LABEL -> {
                phaseStateFlow.value = Phase.INFINITE_CYCLE_PAUSE
            }

            Phase.INFINITE_CYCLE_ACTIVE -> {
                isCycleShown = true
                phaseStateFlow.value = Phase.INFINITE_CYCLE_PAUSE
            }

            Phase.INFINITE_CYCLE_PAUSE -> {
                phaseStateFlow.value = Phase.INFINITE_CYCLE_ACTIVE
            }
        }
    }

    private fun start() {
        viewModelScope.launch {
            // Ждём данные без анимок
            delay(1000)
            // Запускаем анимку лэйбла
            phaseStateFlow.value = Phase.SHOWING_LABEL
        }
    }

}