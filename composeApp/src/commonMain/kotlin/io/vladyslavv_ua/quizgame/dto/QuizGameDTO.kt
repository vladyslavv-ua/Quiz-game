package io.vladyslavv_ua.quizgame.dto

import io.vladyslavv_ua.quizgame.entity.Answer
import kotlinx.serialization.Serializable


data class QuizGameDTO(
    val category: String,
    val difficulty: String,
    val answers: List<Answer>,
    val question: String,
) {

}
