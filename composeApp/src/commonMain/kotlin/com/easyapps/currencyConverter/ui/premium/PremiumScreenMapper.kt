package com.easyapps.currencyConverter.ui.premium

import com.easyapps.currencyConverter.core.common.resource.Resource
import com.easyapps.currencyConverter.core.common.resource.ResourceStatus
import com.easyapps.currencyConverter.core.common.textWrapper.LangMapTextWrapper
import com.easyapps.currencyConverter.core.common.textWrapper.toTextWrapper
import com.easyapps.currencyConverter.core.ui.button.ButtonUIState
import com.easyapps.currencyConverter.data.repository.billing.model.BillingData
import com.easyapps.currencyConverter.data.repository.billing.model.Subscription
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.PremiumSettings
import com.easyapps.currencyConverter.ui.error.ErrorUIState
import com.easyapps.currencyConverter.ui.premium.components.PremiumDescriptionItem

object PremiumScreenMapper {

    fun createUIState(
        isButtonLoading: Boolean,
        billingDataResource: Resource<BillingData>,
        descriptionItems: List<PremiumSettings.DescriptionItem>
    ): PremiumUIState {
        return when (billingDataResource.status) {
            ResourceStatus.INIT -> PremiumUIState.Loading
            ResourceStatus.ERROR -> PremiumUIState.Error(
                errorUIState = ErrorUIState(
                    textTW = (
                            billingDataResource.requireError().message ?: ""
                            ).toTextWrapper()
                )
            )

            ResourceStatus.LOADING -> PremiumUIState.Loading
            ResourceStatus.SUCCESS -> {
                mapSuccess(
                    billingData = billingDataResource.data ?: return PremiumUIState.Loading, // TODO
                    isButtonLoading = isButtonLoading,
                    descriptionItems = descriptionItems
                )
            }
        }
    }

    private fun mapSuccess(
        billingData: BillingData,
        isButtonLoading: Boolean,
        descriptionItems: List<PremiumSettings.DescriptionItem>
    ): PremiumUIState.Success {
        return PremiumUIState.Success(
            items = descriptionItems.map { it.toUI() },
            monthly = billingData.monthly.toPurchaseItemUIState(),
            yearly = billingData.yearly.toPurchaseItemUIState(),
            always = billingData.always.toPurchaseItemUIState(),
            bottomButtonUIState = ButtonUIState(
                isLoading = isButtonLoading
            )
        )
    }

    private fun Subscription?.toPurchaseItemUIState(): PurchaseItemUIState? {
        this ?: return null

        return PurchaseItemUIState(
            id = productId,
            type = "test".toTextWrapper(),
            comment = "test".toTextWrapper(),
            price = priceText.toTextWrapper(),
            isSelected = bought,
            pricePerMonth = null,
            offerToken = this.offerToken
        )
    }

    private fun PremiumSettings.DescriptionItem.toUI(): PremiumDescriptionItem {
        return PremiumDescriptionItem(
            itemId = this.order,
            title = LangMapTextWrapper(
                this.titleLangMap
            ),
            subtitle = descriptionLangMap?.let {
                LangMapTextWrapper(
                    langMap = it
                )
            }
        )
    }

}