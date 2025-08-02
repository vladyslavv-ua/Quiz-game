package io.vladyslavv_ua.quizgame.sound

import kotlinx.coroutines.CoroutineScope
import java.io.File

actual class SoundPlayer actual constructor(filepath: String, coroutineScope: CoroutineScope) {
    private val filepath = filepath
    actual fun play() {

    }
}