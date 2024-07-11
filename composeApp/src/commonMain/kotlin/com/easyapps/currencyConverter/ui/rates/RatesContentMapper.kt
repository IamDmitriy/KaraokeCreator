package com.easyapps.currencyConverter.ui.rates

import com.easyapps.currencyConverter.core.common.textWrapper.LangMapTextWrapper
import com.easyapps.currencyConverter.core.ui.toUi
import com.easyapps.currencyConverter.data.repository.rates.RateItem
import com.easyapps.currencyConverter.data.repository.rates.RatesInfoData
import com.easyapps.currencyConverter.ui.rates.models.BaseListItem
import com.easyapps.currencyConverter.ui.rates.models.HeaderItemUiState
import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState
import com.easyapps.currencyConverter.ui.rates.models.RatesScreenUiState
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime

class RatesContentMapper {

    companion object {
        private val decimalNumberRegExp = Regex("\\d+(\\.\\d{0,3})?")
    }

    fun mapSuccess(
        ratesInfoData: RatesInfoData
    ): RatesScreenUiState.Success {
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

        val lastUpdateText = "Последнее обновление базы:${dateText} "

        val sourceData = "Курсы валют, API: https://www.cbr-xml-daily.ru/"

        val x = ratesInfoData.rateItems.groupBy { it.isPinned }
        val pinned = x[true]?.map { it.toUi() } ?: emptyList()
        val unpinned = x[false]?.map { it.toUi() } ?: emptyList()

        val hasPinned = pinned.isNotEmpty()

        val result = mutableListOf<BaseListItem>()

        if (hasPinned) {
            result.add(
                HeaderItemUiState(
                    text = "Закреплённые"
                )
            )
            result.addAll(pinned)
        }

        result.add(
            HeaderItemUiState(
                text = "Все валюты"
            )
        )
        result.addAll(unpinned)

        return RatesScreenUiState.Success(
            listItems = result,
            baseRateItemUiState = ratesInfoData.baseRateItem.toUi(),
            infoText = "$lastUpdateText\n$sourceData"
        )
    }

    private fun RateItem.toUi(): RateItemUiState {
        return RateItemUiState(
            code = code,
            nameTW = LangMapTextWrapper(langMap = nameLangMap),
            value = value.toUi(),
            rate = rate.toUi(),
            isPinned = isPinned,
            pinnedOrder = if (isPinned) order else null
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