package io.vladyslavv_ua.quizgame.network.request

import io.ktor.resources.*

@Resource("api.php")
class QuizApi {
    @Resource("")
    class Retrieve(val parent: QuizApi = QuizApi(), val amount: Int = 10, val encode:String = "base64")
}