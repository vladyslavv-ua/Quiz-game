package io.vladyslavv_ua.quizgame.feature.game.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.vladyslavv_ua.quizgame.feature.game.GameState

@Composable
fun ColumnScope.QuizComponent(quiz: GameState.Quiz, onAnswerClick: (Int) -> Unit) {

    Text(quiz.question)
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        itemsIndexed(quiz.answers) { ind, answer ->
            val backgroundColor by animateColorAsState(
                targetValue = when {
                    quiz.reveal && answer.isCorrect -> Color.Green
                    quiz.reveal -> Color.Red
                    answer.recomended -> Color.Yellow
                    else -> Color.Transparent
                }, label = "BackgroundAnimation"
            )
            OutlinedCard(
                modifier = Modifier.weight(1f),
                onClick = { onAnswerClick(ind) }) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(backgroundColor).padding(16.dp),
                    contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                    Text(answer.answer)
                }
            }

        }
    }

}