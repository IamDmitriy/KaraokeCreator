package com.easyapps.currencyConverter.data.remoteDataSource.ratesStorageImpl

import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.RatesRDS
import dev.gitlive.firebase.storage.FirebaseStorage
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class RatesRDSStorageBuilder {

    fun build(
        firebaseStorage: FirebaseStorage
    ): RatesRDS {
        return RatesRDSStorageImpl(
            client = HttpClient {
                install(ContentNegotiation) {
                    json(
                        json = Json {
                            isLenient = true
                            prettyPrint = true
                            ignoreUnknownKeys = true
                        }
                    )
                }
            },
            firebaseStorage = firebaseStorage
        )
    }

}