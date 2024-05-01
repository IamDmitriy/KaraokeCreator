package com.easyapps.currencyConverter.data.localDataSource.rates

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.textWrapper.LangMapTextWrapper
import com.easyapps.currencyConverter.core.common.utils.StorageDirProvider
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.localDataSource.rates.models.CurrencyLocal
import com.easyapps.currencyConverter.data.localDataSource.rates.models.SavableModel
import com.easyapps.currencyConverter.data.localDataSource.rates.models.StaticModel
import com.easyapps.currencyConverter.data.remoteDataSource.rates.models.RateInfoRemote
import com.easyapps.currencyConverter.model.REORDER_DEBUG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlin.coroutines.CoroutineContext

// Пока не сохраняем это в память
class RatesLDSImpl(
    storageDirProvider: StorageDirProvider
) : RatesLDS, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    private val mutex = Mutex()

    private val staticModels = listOf(
        StaticModel(
            code = "RUB",
            nameTW = LangMapTextWrapper(
                langMap = mapOf(
                    "ru" to "Российский рубль",
                    "en" to "Russian ruble"
                )
            )
        )
    )

    private var savedModelsFlow: MutableStateFlow<List<SavableModel>> =
        MutableStateFlow(value = emptyList())

    override val baseCurrencyCodeFlow: MutableStateFlow<String?> = MutableStateFlow(value = null)

    override val baseCurrencyValueFlow: MutableStateFlow<Double> = MutableStateFlow(value = 1.0)

    override val cachedRateInfoRemoteFlow: MutableStateFlow<RateInfoRemote?> =
        MutableStateFlow(value = null)

    override val localCurrenciesFlow: Flow<List<CurrencyLocal>> =
        savedModelsFlow.map { savableModelList ->
            val result = mutableListOf<CurrencyLocal>()

            savableModelList.forEach { savableModel ->
                val staticModel = staticModels.find {
                    it.code.equals(other = savableModel.code, ignoreCase = true)
                }

                result.add(
                    CurrencyLocal(
                        code = savableModel.code,
                        order = savableModel.pinnedOrder,
                        nameTW = staticModel?.nameTW,
                        isPinned = savableModel.isPinned
                    )
                )
            }

            result
        }

    override fun saveBaseCurrencyCode(code: String) {
        baseCurrencyCodeFlow.value = code
    }

    override fun saveRateInfoRemote(rateInfoRemote: RateInfoRemote) {
        cachedRateInfoRemoteFlow.value = rateInfoRemote
    }

    override fun switchPinCurrency(code: String) {
        launch {
            mutex.withLock {
                val newList = savedModelsFlow.value.toMutableList()
                val oldModel = newList.find {
                    it.code.equals(other = code, ignoreCase = true)
                }

                if (oldModel != null) {
                    newList.remove(oldModel)
                } else {
                    newList.add(
                        SavableModel(
                            code = code,
                            isPinned = true,
                            pinnedOrder = -1
                        )
                    )
                }

                savedModelsFlow.value = newList
                    .sortedBy { it.pinnedOrder }
                    .mapIndexed { index, savableModel ->
                        savableModel.copy(pinnedOrder = index)
                    }
            }
        }
    }

    override fun setNewPinedOrder(
        code: String,
        insteadOfCode: String?
    ) {
        log("RatesLDS setNewPinedOrder", REORDER_DEBUG_TAG)
        launch {
            log("RatesLDS setNewPinedOrder launch", REORDER_DEBUG_TAG)
            log("mutex.isLocked = ${mutex.isLocked}", REORDER_DEBUG_TAG)
            mutex.withLock {
                log("RatesLDS setNewPinedOrder mutex", REORDER_DEBUG_TAG)
                val oldList = savedModelsFlow.value
                log("oldList = $oldList", REORDER_DEBUG_TAG)
                val insteadOfModel = savedModelsFlow.value.find {
                    it.code.equals(
                        other = insteadOfCode,
                        ignoreCase = true
                    )
                }

                log("insteadOfModel = $insteadOfModel", REORDER_DEBUG_TAG)

                val newOrder = insteadOfModel
                    ?.pinnedOrder
                    ?: oldList.size

                log("newOrder = $newOrder", REORDER_DEBUG_TAG)

                log(
                    """
                    RatesLDSImpl
                    code = $code
                    insteadOfModel = $insteadOfModel
                    newOrder = $newOrder
                """.trimIndent(), REORDER_DEBUG_TAG
                )

                log("setNewPinedOrderNotBlocking вызываем", REORDER_DEBUG_TAG)
                setNewPinedOrderNotBlocking(
                    code = code,
                    newOrder = newOrder
                )
            }
        }
    }

    override fun setNewPinedOrder(
        code: String,
        newOrder: Int,

        ) {
        launch {
            mutex.withLock {
                setNewPinedOrderNotBlocking(
                    code = code,
                    newOrder = newOrder
                )
            }
        }
    }

    override fun newBaseCurrencyValue(newValue: Double) {
        baseCurrencyValueFlow.value = newValue
    }

    // Mutex должны использовать вызывающие функции
    private fun setNewPinedOrderNotBlocking(
        code: String,
        newOrder: Int
    ) {
        log("setNewPinedOrderNotBlocking внутри", REORDER_DEBUG_TAG)
        val oldList = savedModelsFlow.value
        var newList = oldList.toMutableList()
        val oldModel = newList.find {
            it.code.equals(other = code, ignoreCase = true)
        } ?: return

        newList.remove(oldModel)

        newList = newList
            .map { it.copy(pinnedOrder = it.pinnedOrder * 10) }
            .toMutableList()

        newList.add(
            oldModel.copy(pinnedOrder = newOrder * 10 - 5)
        )

        newList = newList
            .sortedBy { it.pinnedOrder }
            .mapIndexed { index, savableModel ->
                savableModel.copy(pinnedOrder = index)
            }.toMutableList()

        log(
            """
                    RatesLDSImpl
                    oldList = $oldList
                    newList = $newList
                """.trimIndent(), REORDER_DEBUG_TAG
        )

        savedModelsFlow.value = newList
    }

}