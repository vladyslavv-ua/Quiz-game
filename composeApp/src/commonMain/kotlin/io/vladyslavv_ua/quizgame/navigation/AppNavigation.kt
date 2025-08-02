package io.vladyslavv_ua.quizgame.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import io.vladyslavv_ua.quizgame.feature.game.GameScreen
import io.vladyslavv_ua.quizgame.feature.game.GameVM
import io.vladyslavv_ua.quizgame.feature.main.HomeScreen
import org.koin.compose.koinInject

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController, startDestination = TypeSafe.Main) {
        composable<TypeSafe.Main> {
            HomeScreen(navController)
        }
        composable<TypeSafe.Game> {
            val vm: GameVM = koinInject()
            GameScreen(vm, navController)

        }
    }
}