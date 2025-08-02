package io.vladyslavv_ua.quizgame.di

import io.vladyslavv_ua.quizgame.dataSource.QuizDataSource
import io.vladyslavv_ua.quizgame.repo.NetworkRepo
import org.koin.dsl.module
import java.util.*
import kotlin.random.Random

val sharedSingletonModule = module {
    single {
        QuizDataSource(get())
    }
    single {
        NetworkRepo(get())
    }
    single {
        Random(seed = Calendar.getInstance().time.time)
    }
}