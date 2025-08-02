package io.vladyslavv_ua.quizgame.feature.game

import io.vladyslavv_ua.quizgame.entity.ContentStatus

data class GameState(
    val currentBudget: Int = 0,
    val is50to50Used: Boolean = false,
    val isHoleHelpUsed: Boolean = false,
    val isFriendCallUsed: Boolean = false,
    val quizzes: List<Quiz> = emptyList(),
    val isGameLoosen:Boolean = false,
    val isGameWon:Boolean = false,
    val contentStatus: ContentStatus = ContentStatus.Loading,
) {
    data class Quiz(
        val category: String,
        val difficulty: String,
        val answers: List<Answer>,
        val question: String,
        val reveal: Boolean = false,
    )

    data class Answer(val answer: String, val isCorrect: Boolean, val recomended: Boolean = false)

}


sealed class GameIntent {
    data class Use50To50(val answerInd: Int) : GameIntent()
    data class UseHoleHelp(val answerInd: Int) : GameIntent()
    data class UseFriendCall(val answerInd: Int) : GameIntent()
    data class OnAnswer(val answerInd: Int, val currentQuiz: Int) : GameIntent()

}