package io.vladyslavv_ua.quizgame.feature.game

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import io.vladyslavv_ua.quizgame.entity.ContentStatus
import io.vladyslavv_ua.quizgame.feature.game.component.QuizAlertDialog
import io.vladyslavv_ua.quizgame.feature.game.component.QuizComponent
import kotlinx.coroutines.launch

@Composable
fun GameScreen(vm: GameVM, navController: NavController) {
    val state by vm.state.collectAsStateWithLifecycle()
    Scaffold {

        when (state.contentStatus) {
            is ContentStatus.Loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(
                        modifier = Modifier.width(64.dp),
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    )
                }
            }

            is ContentStatus.Success -> {
                GameContent(state, navController) { intent ->
                    vm.onIntent(intent)
                }
            }

            is ContentStatus.Failure -> {}
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameContent(
    state: GameState,
    navController: NavController,
    onIntent: (GameIntent) -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { state.quizzes.size })
    val coroutineScope = rememberCoroutineScope()


    if (state.isGameLoosen) {

        QuizAlertDialog({}) {
            Text("You loose", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(64.dp))
            Button(onClick = {
                navController.popBackStack()
            }) {
                Text("Back")
            }
        }
    }

    if (state.isGameWon) {

        QuizAlertDialog({}) {
            Text("You win", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(64.dp))
            Button(onClick = {
                navController.popBackStack()
            }) {
                Text("Back")
            }
        }
    }

    Surface(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(modifier = Modifier.fillMaxWidth(.75f), horizontalArrangement = Arrangement.SpaceBetween) {
                Button(onClick = {
                    onIntent(GameIntent.UseFriendCall(pagerState.currentPage))
                }, enabled = !state.isFriendCallUsed) {
                    Text("Friend`s call")
                }

                Button(onClick = {
                    onIntent(GameIntent.Use50To50(pagerState.currentPage))
                }, enabled = !state.is50to50Used) {
                    Text("50/50")
                }
                Button(onClick = {
                    onIntent(GameIntent.UseHoleHelp(pagerState.currentPage))
                }, enabled = !state.isHoleHelpUsed) {
                    Text("Hole`s help")
                }
            }

            Text("Current money: ${state.currentBudget}")

            HorizontalPager(
                state = pagerState,
                userScrollEnabled = false,
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.Top
            ) { page ->

                Column {

                    QuizComponent(state.quizzes[page]) { answerInd ->
                        onIntent(GameIntent.OnAnswer(answerInd, page))

                    }

                    if (state.quizzes[page].reveal) {
                        Button(onClick = {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(page + 1)
                            }
                        }) {
                            Text("Next")
                        }
                    }
                }
            }

            Text(
                "${pagerState.currentPage + 1}/${state.quizzes.size}",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}