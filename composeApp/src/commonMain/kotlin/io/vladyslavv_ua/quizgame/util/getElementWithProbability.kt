package io.vladyslavv_ua.quizgame.util

import java.util.*
import kotlin.random.Random


fun <T> getElementWithProbability(
    correctElement: T,
    list: List<T>,
    probability: Double = 0.75
): T {
    val random = Random(seed = Calendar.getInstance().time.time)
    return if (random.nextDouble() < probability) {
        correctElement
    } else {
        list.filter { it != correctElement }.random()
    }
}