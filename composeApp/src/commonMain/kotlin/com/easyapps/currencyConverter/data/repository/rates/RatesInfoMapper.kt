package com.easyapps.currencyConverter.data.repository.rates

import com.easyapps.currencyConverter.data.localDataSource.rates.models.RateSavableModel
import com.easyapps.currencyConverter.data.localDataSource.rates.models.StaticModel
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models.RateInfoRemote

class RatesInfoMapper {

    fun mapSuccessData(
        searchQuery: String,
        staticModels: List<StaticModel>,
        rateInfoRemote: RateInfoRemote,
        rateSavableModelList: List<RateSavableModel>,
        baseCurrencyCode: String?,
        baseCurrencyValue: Double
    ): RatesInfoData {
        val hasSearchQuery = searchQuery.isNotBlank()

        val withSort = mutableListOf<RateItem>()
        val withoutSort = mutableListOf<RateItem>()

        // Индекс для незапиненных валют
        // Отстраиваемся по размеру списка
        var index = rateInfoRemote.rateItemsRemote.size

        for (rate in rateInfoRemote.rateItemsRemote + rateInfoRemote.base) {
            val rateValue = rate.value
            val currencyCode = rate.code

            // Ищем локальную валюту для данного кода
            // TODO возможно стоит задуматься чтобы переделать на мапы по коду валюты
            // я думаю это ускорит процесс
            val rateSavableModel = rateSavableModelList.find {
                it.code.equals(other = currencyCode, ignoreCase = true)
            }
            val staticModel = staticModels.find {
                it.code.equals(other = currencyCode, ignoreCase = true)
            }

            // Проверяем, есть ли инфа по имени валюты
            // если нет - идём дальше
            val nameLangMap = rate.nameLangMap ?: staticModel?.nameLangMap ?: continue

            if (rateSavableModel?.pinnedOrder == null) {
                withoutSort.add(
                    RateItem(
                        code = currencyCode,
                        rate = rateValue,
                        order = index++,
                        nameLangMap = nameLangMap,
                        value = rateValue,
                        isPinned = false,
                        symbol = staticModel?.symbol
                    )
                )
            } else {
                withSort.add(
                    RateItem(
                        code = currencyCode,
                        rate = rateValue,
                        order = rateSavableModel.pinnedOrder,
                        nameLangMap = nameLangMap,
                        value = rateValue,
                        isPinned = true,
                        symbol = staticModel?.symbol
                    )
                )
            }
        }

        val rateItems = (withSort + withoutSort).sortedBy {
            it.order
        }.toMutableList()


        // Ищем базовую валюту в списке и в base
        var baseRateItem = rateItems.find {
            it.code.equals(
                other = baseCurrencyCode,
                ignoreCase = true
            )
        } ?: rateItems.firstOrNull() ?: return RatesInfoData.default

        rateItems.remove(baseRateItem)

        val baseCurrencySelectedAlready = baseRateItem.rate == 1.0

        var result = if (baseCurrencySelectedAlready) {
            rateItems.map {
                it.copy(
                    value = it.rate * baseCurrencyValue
                )
            }
        } else {
            rateItems.map {
                val newRate = it.rate / baseRateItem.rate
                it.copy(
                    rate = newRate,
                    value = newRate * baseCurrencyValue
                )
            }
        }

        baseRateItem = baseRateItem.copy(
            rate = 1.0,
            value = baseCurrencyValue
        )

        if (hasSearchQuery) {
            result = result.filter {
                val codeContains = it.code.contains(other = searchQuery, ignoreCase = true)
                val nameContains = it.nameLangMap.values.find { langName ->
                    langName.contains(other = searchQuery, ignoreCase = true)
                } != null

                codeContains || nameContains
            }
        }

        return RatesInfoData(
            lastUpdateMs = rateInfoRemote.lastUpdateMs,
            rateItems = result,
            baseRateItem = baseRateItem
        )
    }


}