package com.easyapps.currencyConverter.ui.testBilling

import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.model.BILLING_DEBUG_TAG
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class TestBillingViewModel(
    billingRepository: BillingRepository
) : BaseViewModel(), TestBillingListener {

    val uiStateFlow = billingRepository.billingDataResourceFlow.map {
        TestBillingUIState(
            text = it.toString()
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = TestBillingUIState(
            text = ""
        )
    )

    init {
        log("TestBillingViewModel init", BILLING_DEBUG_TAG)
    }
}