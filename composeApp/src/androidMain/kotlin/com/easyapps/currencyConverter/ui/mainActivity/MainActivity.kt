package com.easyapps.currencyConverter.ui.mainActivity

import App
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.mainActivity.observeInterstitialAdEvents
import com.easyapps.currencyConverter.mainActivity.observeOpenAppAdEvents
import com.easyapps.currencyConverter.model.APP_OPEN_AD_DEBUG_TAG
import org.koin.androidx.viewmodel.ext.android.viewModel
import java.util.Locale

class MainActivity : ComponentActivity() {

    private var processLifecycleObserverWasInit = false

    private val viewModel: MainActivityViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        // TODO вынести в инит прилы андроида?
        val code = viewModel.getLanguageCode()
        if (Locale.getDefault().language.equals(other = code, ignoreCase = true)) {
            Locale.setDefault(Locale(code))
        }

        super.onCreate(savedInstanceState)

        setContent { App() }

        // Можно в биллин репо передать чтобы закрыть конкретику в активити
        if (savedInstanceState == null) {
            viewModel.handleNewIntent(intent = intent)
        }

        observeInterstitialAdEvents()

        observeOpenAppAdEvents()

        observeBillingEvents()

        initAppObserver()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        viewModel.handleNewIntent(intent = intent)
    }

    private fun initAppObserver() {
        if (processLifecycleObserverWasInit) return
        processLifecycleObserverWasInit = true

        ProcessLifecycleOwner.get().lifecycle.addObserver(
            object : DefaultLifecycleObserver {
                override fun onStart(owner: LifecycleOwner) {
                    super.onResume(owner)
                    log("ProcessLifecycleOwner 2 onStart", APP_OPEN_AD_DEBUG_TAG)
                    viewModel.appOpenAdRepository.onAppCameFromBackground()
                }

                override fun onCreate(owner: LifecycleOwner) {
                    super.onCreate(owner)
                    log("ProcessLifecycleOwner 2 onCreate", APP_OPEN_AD_DEBUG_TAG)
                }

                override fun onPause(owner: LifecycleOwner) {
                    super.onPause(owner)
                    log("ProcessLifecycleOwner 2 onPause", APP_OPEN_AD_DEBUG_TAG)
                }
            }
        )
    }

    private fun observeOpenAppAdEvents() {
        observeOpenAppAdEvents(
            viewModel = viewModel,
            mainActivity = this
        )
    }

    private fun observeInterstitialAdEvents() {
        observeInterstitialAdEvents(
            viewModel = viewModel,
            mainActivity = this
        )

    }

    private fun observeBillingEvents() {

    }

}