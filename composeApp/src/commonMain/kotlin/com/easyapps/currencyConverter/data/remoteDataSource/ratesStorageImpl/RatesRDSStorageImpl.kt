package com.easyapps.currencyConverter.data.remoteDataSource.ratesStorageImpl

import com.easyapps.currencyConverter.core.common.jsonSerializer
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.RatesRDS
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.models.RateInfoRemote
import dev.gitlive.firebase.storage.FirebaseStorage
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class RatesRDSStorageImpl(
    private val client: HttpClient,
    private val firebaseStorage: FirebaseStorage
) : RatesRDS {

    override suspend fun getRateInfo(): RateInfoRemote {
        log("Запрос в фб сторедж")
        val items = firebaseStorage
            .reference("currencyRate")
            .listAll()
            .items

        log("результат = $items")
        if (items.isEmpty()) throw Exception("Collection is empty")

        // Ищем самый свежий файл
        val maxName = items.mapNotNull {
            it.name.removeSuffix(".json").toLongOrNull()
        }.maxOrNull()?.toString() + ".json"

        val item = items.find {
            it.name.equals(other = maxName, ignoreCase = true)
        } ?: throw Exception()

        val response: String = client.get(
            item.getDownloadUrl()
        ).body()

        val result = jsonSerializer.decodeFromString<RateInfoResponse>(response).toRateInfoRemote()

        return result
    }
}