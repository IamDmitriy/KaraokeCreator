/*
package сom.easyapps.currencyConverter.domain.rates

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import сom.easyapps.currencyConverter.data.repository.rates.RatesRepository

class RatesServiceImpl(
    private val ratesRepository: RatesRepository
) : RatesService {

    private val baseCurrencyUIFlow: MutableStateFlow<CurrencyUI?> = MutableStateFlow(value = null)

    override val currencyInfoDataUIFlow: Flow<CurrencyInfoDataUI> = combine(
        flow = baseCurrencyUIFlow,
        flow2 = ratesRepository.rateInfoResourceFlow
    ) { baseCurrency, sourceInfo ->
        if (baseCurrency == null) {
            sourceInfo
        } else {
            calculateNewCurrencyInfo(
                newBaseCurrency = baseCurrency,
                sourceInfo = sourceInfo
            )
        }
    }

    override fun selectBaseCurrency(currencyUI: CurrencyUI) {
        baseCurrencyUIFlow.value = currencyUI
    }

    override fun setOrder(currencyUI: CurrencyUI, newOrder: Int) {
        ratesRepository.setOrder(currencyUI, newOrder)
    }

    private fun calculateNewCurrencyInfo(
        sourceInfo: CurrencyInfoDataUI,
        newBaseCurrency: CurrencyUI
    ): CurrencyInfoDataUI {
        // Добавляем старую базовую валюту в общем список
        val currencies: MutableList<CurrencyUI> =
            (sourceInfo.currencies + sourceInfo.baseCurrency).toMutableList()

        // Находим новую валюту в списке
        val oldCurrency = currencies.find {
            it.code == newBaseCurrency.code
        }!!
        // Выпиливаем её из списка тк на ui она будет в диалоге
        currencies.remove(oldCurrency)
        // Находим старый курс
        val oldRate = oldCurrency.rate

        val newCurrencyList = currencies.map {
            CurrencyUI(
                code = it.code,
                rate = it.rate / oldRate,
                order = it.order,
                nameTW = it.nameTW
            )
        }

        return CurrencyInfoDataUI(
            currencies = newCurrencyList,
            baseCurrency = newBaseCurrency
        )
    }
}*/
