package io.vladyslavv_ua.quizgame.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class TypeSafe(val destination: String) {
    @Serializable
    data object Main : TypeSafe("main")

    @Serializable
    data object Game : TypeSafe("game")
}