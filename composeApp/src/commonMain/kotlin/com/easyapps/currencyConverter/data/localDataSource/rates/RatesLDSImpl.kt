package com.easyapps.currencyConverter.data.localDataSource.rates

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.core.common.textWrapper.LangMapTextWrapper
import com.easyapps.currencyConverter.core.common.utils.StorageDirProvider
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.localDataSource.rates.models.CurrencyLocal
import com.easyapps.currencyConverter.data.localDataSource.rates.models.SavableModel
import com.easyapps.currencyConverter.data.localDataSource.rates.models.StaticModel
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models.RateInfoRemote
import com.easyapps.currencyConverter.model.STORAGE_DEBUG_TAG
import io.github.xxfast.kstore.KStore
import io.github.xxfast.kstore.extensions.updatesOrEmpty
import io.github.xxfast.kstore.file.storeOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import okio.Path.Companion.toPath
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

    private val savableModelsStore: KStore<List<SavableModel>> = storeOf(
        file = (storageDirProvider.storageDir + "/RatesLDSImpl_savableModels").toPath()
    )
    private val cachedRateInfoRemoteStore: KStore<RateInfoRemote> = storeOf(
        file = (storageDirProvider.storageDir + "/RatesLDSImpl_cachedRateInfoRemote").toPath()
    )
    private val baseCurrencyCodeStore: KStore<String> = storeOf(
        file = (storageDirProvider.storageDir + "/RatesLDSImpl_baseCurrencyCode").toPath(),
    )
    private val baseCurrencyValueStore: KStore<Double> = storeOf(
        file = (storageDirProvider.storageDir + "/RatesLDSImpl_baseCurrencyValueStore").toPath(),
        default = 1.0
    )

    private val savedModelsFlow: Flow<List<SavableModel>> = savableModelsStore
        .updatesOrEmpty
        .stateIn(
            scope = this,
            started = SharingStarted.WhileSubscribed(),
            initialValue = emptyList()
        )

    override val baseCurrencyCodeFlow: Flow<String?> = baseCurrencyCodeStore
        .updates
        .stateIn(
            scope = this,
            started = SharingStarted.WhileSubscribed(),
            initialValue = null
        )

    override val baseCurrencyValueFlow: Flow<Double?> = baseCurrencyValueStore
        .updates
        .map {
            log("baseCurrencyValueFlow map = $it", STORAGE_DEBUG_TAG)
            it
        }.stateIn(
            scope = this,
            started = SharingStarted.WhileSubscribed(),
            initialValue = null
        )

    override val cachedRateInfoRemoteFlow: Flow<RateInfoRemote?> = cachedRateInfoRemoteStore
        .updates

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
                        pinnedOrder = savableModel.pinnedOrder,
                        nameTW = staticModel?.nameTW,
                        isPinned = savableModel.isPinned
                    )
                )
            }

            result
        }

    override fun saveBaseCurrencyCode(code: String) {
        launch { baseCurrencyCodeStore.set(value = code) }
    }

    override fun saveRateInfoRemote(rateInfoRemote: RateInfoRemote) {
        launch {
            runCatching {
                cachedRateInfoRemoteStore.set(rateInfoRemote)
            }.onFailure {
                log(it)
            }
        }
    }

    override fun switchPinCurrency(code: String) {
        launch {
            mutex.withLock { // Возможно тут мутекс не нужен
                savableModelsStore.update { curList ->
                    val newList = curList?.toMutableList() ?: mutableListOf()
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

                    newList
                        .sortedBy { it.pinnedOrder }
                        .mapIndexed { index, savableModel ->
                            savableModel.copy(pinnedOrder = index)
                        }
                }
            }
        }
    }

    override fun setNewPinedOrder(
        code: String,
        insteadOfCode: String?
    ) {
        launch {
            mutex.withLock {
                savableModelsStore.update { l ->
                    val oldList = l ?: emptyList()
                    val insteadOfModel = oldList.find {
                        it.code.equals(
                            other = insteadOfCode,
                            ignoreCase = true
                        )
                    }

                    val newOrder = insteadOfModel
                        ?.pinnedOrder
                        ?: oldList.size

                    val newList = reorderList(
                        code = code,
                        oldList = oldList,
                        newOrder = newOrder
                    )

                    newList
                }
            }
        }
    }

    override fun setNewPinedOrder(
        code: String,
        newOrder: Int
    ) {
        launch {
            mutex.withLock {
                savableModelsStore.update { l ->
                    val oldList = l ?: emptyList()

                    reorderList(
                        code = code,
                        oldList = oldList,
                        newOrder = newOrder
                    )

                }
            }
        }
    }

    override fun newBaseCurrencyValue(newValue: Double) {
        log("newBaseCurrencyValue = $newValue", STORAGE_DEBUG_TAG)
        launch { baseCurrencyValueStore.set(newValue) }
    }

    private fun reorderList(
        oldList: List<SavableModel>,
        code: String,
        newOrder: Int
    ): List<SavableModel> {
        var newList = oldList.toMutableList()
        val oldModel = newList.find {
            it.code.equals(other = code, ignoreCase = true)
        } ?: return oldList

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

        return newList
    }

}