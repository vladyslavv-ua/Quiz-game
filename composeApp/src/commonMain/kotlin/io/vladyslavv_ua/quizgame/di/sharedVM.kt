package io.vladyslavv_ua.quizgame.di

import io.vladyslavv_ua.quizgame.feature.game.GameVM
import org.koin.dsl.module

val sharedVMModule = module {

    factory {
        GameVM(get(), get())
    }

}