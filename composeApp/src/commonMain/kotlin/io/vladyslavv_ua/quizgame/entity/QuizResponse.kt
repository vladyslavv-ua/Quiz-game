package io.vladyslavv_ua.quizgame.entity


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class QuizResponse(
    @SerialName("response_code")
    val responseCode: Int,
    @SerialName("results")
    val quizzes: List<Quiz>
)