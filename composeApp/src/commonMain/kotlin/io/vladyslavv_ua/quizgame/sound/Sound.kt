package io.vladyslavv_ua.quizgame.sound

import kotlinx.coroutines.CoroutineScope
import java.io.ByteArrayInputStream
import javax.sound.sampled.AudioInputStream

expect public class SoundPlayer(filepath: String, coroutineScope: CoroutineScope) {
    fun play(): Unit
}