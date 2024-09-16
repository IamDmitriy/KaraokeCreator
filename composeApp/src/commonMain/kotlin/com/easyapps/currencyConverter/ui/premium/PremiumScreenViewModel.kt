package com.easyapps.currencyConverter.ui.premium

import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.core.common.conditions.conditions.ConditionsCheckParamsProvider
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.data.repository.remoteSettings.RemoteSettingsRepository
import com.easyapps.currencyConverter.ui.error.toUI
import com.easyapps.currencyConverter.ui.premium.PremiumScreenViewModel.ButtonAction.CANCEL
import com.easyapps.currencyConverter.ui.premium.PremiumScreenViewModel.ButtonAction.RESTORE
import com.easyapps.currencyConverter.ui.premium.PremiumScreenViewModel.ButtonAction.UNKNOWN
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PremiumScreenViewModel(
    remoteSettingRepository: RemoteSettingsRepository,
    private val billingRepository: BillingRepository,
    private val conditionsCheckParamsProvider: ConditionsCheckParamsProvider
) : BaseViewModel(), PremiumListener {

    enum class ButtonAction {
        RESTORE,
        CANCEL,
        UNKNOWN
    }

    private var buttonAction: ButtonAction = UNKNOWN

    private var buttonLoadingStateFlow = MutableStateFlow(value = false)

    private val descriptionItems = remoteSettingRepository
        .remoteSettingsFlow
        .map { it.premiumSettings.descriptionItems }
        .map { item -> item.filter { it.conditions.check(params = conditionsCheckParamsProvider.provide()) } }

    val uiStateFlow: StateFlow<PremiumUIState> = combine(
        flow = billingRepository.billingDataResourceFlow,
        flow2 = buttonLoadingStateFlow,
        flow3 = descriptionItems
    ) { billingDataResource, isButtonLoading, descriptionItems ->
        PremiumScreenMapper.createUIState(
            billingDataResource = billingDataResource,
            isButtonLoading = isButtonLoading,
            descriptionItems = descriptionItems
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = PremiumUIState.Loading
    )

    init {
        billingRepository.refresh()
    }

    override fun onBottomButtonClicked() {
        when (buttonAction) {
            RESTORE -> billingRepository.restore()
            CANCEL -> billingRepository.cancel()
            UNKNOWN -> return
        }
    }

    override fun onPurchaseItemClicked(item: PurchaseItemUIState) {
        viewModelScope.launch {
            runCatching {
                billingRepository.buy(
                    productId = item.id,
                    offerToken = item.offerToken
                )
            }.onSuccess {

            }.onFailure {
                showError(
                    errorUIState = it.toUI()
                )
            }
        }
    }
}