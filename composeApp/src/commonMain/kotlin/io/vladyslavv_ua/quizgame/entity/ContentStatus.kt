package io.vladyslavv_ua.quizgame.entity

sealed class ContentStatus {
    data object Loading : ContentStatus()
    data object Success : ContentStatus()
    data object Failure : ContentStatus()
}