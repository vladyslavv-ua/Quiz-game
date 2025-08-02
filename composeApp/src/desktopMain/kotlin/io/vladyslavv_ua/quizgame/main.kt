package io.vladyslavv_ua.quizgame

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.vladyslavv_ua.quizgame.di.platformSpecificModule
import io.vladyslavv_ua.quizgame.di.sharedSingletonModule
import io.vladyslavv_ua.quizgame.di.sharedVMModule
import org.koin.core.context.GlobalContext.startKoin

fun main() = application {
    startKoin {
        modules(platformSpecificModule, sharedSingletonModule, sharedVMModule)
    }
    Window(
        onCloseRequest = ::exitApplication,
        title = "QuizGame",
    ) {
        App()
    }
}