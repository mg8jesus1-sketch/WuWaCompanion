package com.jesus.wuwacompanion

import android.app.Application
import com.jesus.wuwacompanion.di.AppContainer

/** Crea el contenedor de dependencias una sola vez para toda la app. */
class WuWaApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
