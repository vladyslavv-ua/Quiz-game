package io.vladyslavv_ua.quizgame.sound

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.ExperimentalResourceApi
import quizgame.composeapp.generated.resources.Res
import javax.sound.sampled.*


@OptIn(ExperimentalResourceApi::class)
actual class SoundPlayer actual constructor(filepath: String, coroutineScope: CoroutineScope) {
    private val clip: Clip
    private lateinit var volumeControl: FloatControl
    private val filePath = filepath

    private var isPlaying: Boolean = false

    init {
        clip = AudioSystem.getClip()

        clip.addLineListener { ev ->
            if (ev.type === LineEvent.Type.STOP) {
                isPlaying = false
                synchronized(clip) {
                    (clip as Object).notify()
                }
            }
        }
        coroutineScope.launch {
            val audioInputStream =
                AudioSystem.getAudioInputStream(Res.readBytes(filePath).inputStream())
            clip.open(audioInputStream)
            volumeControl = clip.getControl(FloatControl.Type.MASTER_GAIN) as FloatControl
            volumeControl.value = .7f
        }
    }

    actual fun play() {
        if (!isPlaying) {
            clip.framePosition = 0;
            clip.start();
            isPlaying = true;
        }

    }

}