package io.vladyslavv_ua.quizgame.di

import io.ktor.client.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.resources.*
import io.ktor.serialization.kotlinx.json.*
import io.vladyslavv_ua.quizgame.API_URL
import kotlinx.serialization.json.Json
import org.koin.dsl.module
import java.net.InetSocketAddress
import java.net.Proxy

actual val platformSpecificModule = module {
    single {
        HttpClient(Android) {
            engine {
                connectTimeout = 100_000
                socketTimeout = 100_000
            }
            install(Resources)
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                })
            }
            defaultRequest {
                url(API_URL)
            }
        }
    }

}