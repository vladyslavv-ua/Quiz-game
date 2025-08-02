package io.vladyslavv_ua.quizgame

import android.app.Application
import io.vladyslavv_ua.quizgame.di.platformSpecificModule
import io.vladyslavv_ua.quizgame.di.sharedSingletonModule
import io.vladyslavv_ua.quizgame.di.sharedVMModule
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.koinApplication

class AndroidApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        koinApplication {
            androidContext(this@AndroidApplication)
            modules(platformSpecificModule, sharedSingletonModule, sharedVMModule)

        }
    }
}