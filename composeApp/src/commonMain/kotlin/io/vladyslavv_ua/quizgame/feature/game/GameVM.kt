package io.vladyslavv_ua.quizgame.feature.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.vladyslavv_ua.quizgame.entity.ContentStatus
import io.vladyslavv_ua.quizgame.repo.NetworkRepo
import io.vladyslavv_ua.quizgame.util.getElementWithProbability
import io.vladyslavv_ua.quizgame.sound.SoundPlayer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.ExperimentalResourceApi
import kotlin.random.Random

class GameVM(private val repo: NetworkRepo, private val random: Random) : ViewModel() {
    private val _state = MutableStateFlow(GameState())
    val state = _state.asStateFlow()

    private val successPlayer = SoundPlayer("files/success.wav", viewModelScope)
    private val failPlayer = SoundPlayer("files/fail.wav", viewModelScope)


    init {

        viewModelScope.launch(Dispatchers.IO) {

            val quiz = repo.retrieveQuiz()
            _state.update {
                it.copy(
                    quizzes = quiz.map { jit ->
                        GameState.Quiz(
                            category = jit.category,
                            difficulty = jit.difficulty,
                            answers = jit.answers.map { answer ->
                                GameState.Answer(answer.answer, answer.isCorrect)
                            },
                            question = jit.question,
                        )
                    },
                    contentStatus = ContentStatus.Success,
                )

            }
            println(_state.value)
        }
    }

    fun onIntent(intent: GameIntent) {
        when (intent) {
            is GameIntent.Use50To50 -> {
                use50To50(intent.answerInd)
            }

            is GameIntent.UseHoleHelp -> {
                useHolesHelp(intent.answerInd)
            }

            is GameIntent.UseFriendCall -> {
                friendsCall(intent.answerInd)
            }

            is GameIntent.OnAnswer -> {
                checkAnswer(intent.answerInd, intent.currentQuiz)
            }
        }
    }

    private fun friendsCall(quizIndex: Int) {
        val currentQuiz = _state.value.quizzes[quizIndex]
        val suggestedAnswer =
            getElementWithProbability(currentQuiz.answers.first { it.isCorrect }, currentQuiz.answers, 0.75)
        val updatedAnswers = currentQuiz.answers.map { answer ->
            if (answer.answer == suggestedAnswer.answer) {
                return@map suggestedAnswer.copy(recomended = true)
            }
            return@map answer
        }

        val updatedQuiz = currentQuiz.copy(answers = updatedAnswers)

        _state.update {
            it.copy(
                quizzes = it.quizzes.toMutableList().apply { this[quizIndex] = updatedQuiz },
                isFriendCallUsed = true
            )
        }
        println(_state.value.quizzes[quizIndex])
    }

    private fun use50To50(quizIndex: Int) {
        val currentQuiz = _state.value.quizzes[quizIndex]
        val correctAnswer = currentQuiz.answers.first { it.isCorrect }
        val incorrectAnswer = currentQuiz.answers.filter { !it.isCorrect }.random(random)

        val updatedQuiz = currentQuiz.copy(answers = listOf(correctAnswer, incorrectAnswer).shuffled())

        _state.update {
            it.copy(
                quizzes = it.quizzes.toMutableList().apply { this[quizIndex] = updatedQuiz },
                is50to50Used = true
            )
        }
        println(_state.value.quizzes[quizIndex])
    }

    private fun useHolesHelp(quizIndex: Int) {
        val currentQuiz = _state.value.quizzes[quizIndex]
        val hallsAnswer = List(10) {
            currentQuiz.answers.random(random)
        }
        val numbersByElement = hallsAnswer.groupingBy { it }.eachCount()
        val suggestedAnswer = numbersByElement.maxBy { it.value }.key

        println(numbersByElement)
        val updatedAnswers = currentQuiz.answers.map { answer ->
            if (answer.answer == suggestedAnswer.answer) {
                return@map suggestedAnswer.copy(recomended = true)
            }
            return@map answer
        }

        val updatedQuiz = currentQuiz.copy(answers = updatedAnswers)

        _state.update {
            it.copy(
                quizzes = it.quizzes.toMutableList().apply { this[quizIndex] = updatedQuiz },
                isHoleHelpUsed = true
            )
        }
        println(_state.value.quizzes[quizIndex])
    }

    @OptIn(ExperimentalResourceApi::class)
    private fun checkAnswer(answerIndex: Int, currentQuiz: Int) {
        val newQuizes = _state.value.quizzes.mapIndexed { index, quiz ->
            if (index == currentQuiz) {
                return@mapIndexed quiz.copy(reveal = true)
            }
            return@mapIndexed quiz
        }

        val currentQuiz = _state.value.quizzes[currentQuiz]
        if (currentQuiz.answers[answerIndex].isCorrect) {
            _state.update {
                it.copy(currentBudget = it.currentBudget + 100_000)
            }

            successPlayer.play()
        } else {
            _state.update {
                it.copy(isGameLoosen = true)
            }
            failPlayer.play()
        }
        if (_state.value.currentBudget == 1_000_000) {
            _state.update {
                it.copy(isGameWon = true)
            }
        }
        _state.update {
            it.copy(quizzes = newQuizes)
        }

    }
}
