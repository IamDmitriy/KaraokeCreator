package com.easyapps.currencyConverter.mainActivity

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleCoroutineScope
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.APP_OPEN_AD_DEBUG_TAG
import com.easyapps.currencyConverter.model.INTERSTITIAL_AD_DEBUG_TAG
import com.easyapps.currencyConverter.ui.mainActivity.MainActivity
import com.easyapps.currencyConverter.ui.mainActivity.MainActivityViewModel
import com.yandex.mobile.ads.appopenad.AppOpenAdEventListener
import com.yandex.mobile.ads.common.AdError
import com.yandex.mobile.ads.common.ImpressionData
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener
import kotlinx.coroutines.launch

fun observeOpenAppAdEvents(
    viewModel: MainActivityViewModel,
    mainActivity: MainActivity
) {
}

fun observeInterstitialAdEvents(
    viewModel: MainActivityViewModel,
    mainActivity: MainActivity
) {

}

fun observeBillingEvents(
    viewModel: MainActivityViewModel,
    mainActivity: MainActivity
) {

}