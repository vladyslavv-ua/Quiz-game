package io.vladyslavv_ua.quizgame.dataSource

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.resources.*
import io.ktor.client.request.*
import io.ktor.client.request.get
import io.ktor.client.statement.*
import io.vladyslavv_ua.quizgame.entity.Quiz
import io.vladyslavv_ua.quizgame.entity.QuizResponse

import io.vladyslavv_ua.quizgame.network.request.QuizApi

class QuizDataSource(private val httpClient: HttpClient) {
    suspend fun retrieveQuiz(): QuizResponse {
        val response = httpClient.get(QuizApi.Retrieve(amount = 10))
//        println(response.bodyAsText())

        return response.body()
    }
}