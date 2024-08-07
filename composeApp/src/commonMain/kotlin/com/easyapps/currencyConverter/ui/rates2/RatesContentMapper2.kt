package com.easyapps.currencyConverter.ui.rates2

import com.easyapps.currencyConverter.core.common.textWrapper.LangMapTextWrapper
import com.easyapps.currencyConverter.core.common.textWrapper.StringResTextWrapper
import com.easyapps.currencyConverter.core.common.textWrapper.toTextWrapper
import com.easyapps.currencyConverter.core.ui.toUi
import com.easyapps.currencyConverter.data.repository.rates.RateItem
import com.easyapps.currencyConverter.data.repository.rates.RatesInfoData
import com.easyapps.currencyConverter.ui.rates2.models.BaseRatesListItem
import com.easyapps.currencyConverter.ui.rates2.models.HeaderItemUIState
import com.easyapps.currencyConverter.ui.rates2.models.RateItemUIState
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.all_currencies
import currencyconverter.composeapp.generated.resources.ic_pin_filled
import currencyconverter.composeapp.generated.resources.ic_pin_off_outlined
import currencyconverter.composeapp.generated.resources.last_update
import currencyconverter.composeapp.generated.resources.pinned
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.ExperimentalResourceApi

class RatesContentMapper2 {

    companion object {
        private val decimalNumberRegExp = Regex("\\d+(\\.\\d{0,3})?")
    }

    @OptIn(ExperimentalResourceApi::class)
    fun mapSuccess(
        ratesInfoData: RatesInfoData
    ): RatesUIState2.Success {
        //Последнее обновление базы: 15.10.2023г
        // Источник данных о курсах валют: https://www.some.com/
        val instant = Instant.fromEpochMilliseconds(ratesInfoData.lastUpdateMs).toLocalDateTime(
            TimeZone.currentSystemDefault()
        )
        val format = LocalDateTime.Format {
            hour()
            char(':')
            minute()
            char(' ')
            dayOfMonth()
            char('.')
            monthNumber()
            char('.')
            year()
        }
        val dateText = instant.format(format)

        val lastUpdateText = StringResTextWrapper(
            res = Res.string.last_update,
            args = listOf(
                dateText
            )
        )

        val (pinned, unpinned) = ratesInfoData.rateItems
            .map { it.toUi() }
            .partition { it.isPinned }

        val hasPinned = pinned.isNotEmpty()

        val result = mutableListOf<BaseRatesListItem>()

        if (hasPinned) {
            result.add(
                HeaderItemUIState(
                    textTW = Res.string.pinned.toTextWrapper(),
                    iconRes = Res.drawable.ic_pin_filled
                )
            )
            result.addAll(pinned)
        }

        result.add(
            HeaderItemUIState(
                textTW = Res.string.all_currencies.toTextWrapper(),
                iconRes = Res.drawable.ic_pin_off_outlined
            )
        )
        result.addAll(unpinned)

        return RatesUIState2.Success(
            listItems = result,
            lastUpdateTW = lastUpdateText,
            baseRateItemUiState = ratesInfoData.baseRateItem.toUi()
        )
    }

    private fun RateItem.toUi(): RateItemUIState {
        return RateItemUIState(
            code = code,
            nameTW = LangMapTextWrapper(langMap = nameLangMap),
            value = value.toUi(),
            rate = rate.toUi(),
            isPinned = isPinned,
            pinnedOrder = if (isPinned) order else null,
            symbol = symbol
        )
    }

    fun mapValidDecimalInputValue(
        newValue: String,
        oldValue: String
    ): String {
        if (newValue.isBlank()) return ""

        val maybeDecimal = decimalNumberRegExp.matches(newValue)
        if (maybeDecimal) {
            return newValue
        }

        return oldValue
    }
}