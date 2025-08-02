package io.vladyslavv_ua.quizgame

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import io.vladyslavv_ua.quizgame.navigation.AppNavigation
import io.vladyslavv_ua.quizgame.ui.theme.AppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    val navController: NavHostController = rememberNavController()
    AppTheme {
        AppNavigation(navController)
    }
}