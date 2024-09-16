package com.easyapps.currencyConverter.ui.premium

import androidx.lifecycle.viewModelScope
import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.textWrapper.toTextWrapper
import com.easyapps.currencyConverter.core.ui.BaseViewModel
import com.easyapps.currencyConverter.data.repository.billing.BillingRepository
import com.easyapps.currencyConverter.data.repository.billing.models.BillingData
import com.easyapps.currencyConverter.ui.error.ErrorUIState
import com.easyapps.currencyConverter.ui.error.toUI
import com.easyapps.currencyConverter.ui.premium.PremiumScreenViewModel.ButtonAction.CANCEL
import com.easyapps.currencyConverter.ui.premium.PremiumScreenViewModel.ButtonAction.RESTORE
import com.easyapps.currencyConverter.ui.premium.PremiumScreenViewModel.ButtonAction.UNKNOWN
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PremiumScreenViewModel(
    private val billingRepository: BillingRepository
) : BaseViewModel(), PremiumListener {

    enum class ButtonAction {
        RESTORE,
        CANCEL,
        UNKNOWN
    }

    private var buttonAction: ButtonAction = UNKNOWN

    private var buttonLoadingStateFlow = MutableStateFlow(value = false)

    val uiStateFlow: StateFlow<PremiumUIState> =
        billingRepository.billingDataResource.map { resource ->
            when (resource.status) {
                // TODO init state после мёрджа -> PremiumUIState.Loading
                ResourceStatus.ERROR -> PremiumUIState.Error(
                    errorUIState = ErrorUIState(
                        textTW = (resource.requireError().message ?: "").toTextWrapper() // todo
                    )
                )

                ResourceStatus.LOADING -> PremiumUIState.Loading
                ResourceStatus.SUCCESS -> TODO()
            }
        }.stateIn(
            scope =
        )

    private fun createUIState(
        isButtonLoading: Boolean,
        billingDataResource: Resource<BillingData>
    ): PremiumUIState {
        return when (billingDataResource.status) {
            // TODO init state после мёрджа -> PremiumUIState.Loading
            ResourceStatus.ERROR -> PremiumUIState.Error(
                errorUIState = ErrorUIState(
                    textTW = (billingDataResource.requireError().message
                        ?: "").toTextWrapper() // todo
                )
            )

            ResourceStatus.LOADING -> PremiumUIState.Loading
            ResourceStatus.SUCCESS -> {
                mapSuccess(
                    billingData = billingDataResource.requireData(),
                    isButtonLoading = isButtonLoading
                )
            }
        }
    }

    private fun mapSuccess(
        billingData: BillingData,
        isButtonLoading: Boolean
    ): PremiumUIState.Success {
        return PremiumUIState.Success(
            items =,
            monthly =,
            yearly =,
            always =,
            bottomButtonUIState =
        )
    }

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
                billingRepository.buy(item.id)
            }.onSuccess {

            }.onFailure {
                showError(
                    errorUIState = it.toUI()
                )
            }
        }
    }
}