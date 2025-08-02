package io.vladyslavv_ua.quizgame.repo

import io.vladyslavv_ua.quizgame.dataSource.QuizDataSource
import io.vladyslavv_ua.quizgame.dto.QuizGameDTO
import io.vladyslavv_ua.quizgame.entity.Answer
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

@OptIn(ExperimentalEncodingApi::class)
class NetworkRepo(private val dataSource: QuizDataSource) {
    suspend fun retrieveQuiz(): List<QuizGameDTO> {
        val response = dataSource.retrieveQuiz()
        return response.quizzes.map {
            val answers = listOf(it.incorrectAnswers.map { jid ->

                Answer(
                    answer = Base64.decode(jid).decodeToString(),
                    false
                )
            } + Answer(Base64.decode(it.correctAnswer).decodeToString(), true))
                .flatten().shuffled()
            QuizGameDTO(
                category = it.category,
                question = Base64.Default.decode(it.question).decodeToString(),
                answers = answers,
                difficulty = it.difficulty,
            )
        }
    }
}