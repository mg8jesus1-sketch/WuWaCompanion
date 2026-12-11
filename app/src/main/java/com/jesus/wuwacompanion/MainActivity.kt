package com.jesus.wuwacompanion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.jesus.wuwacompanion.navigation.AppNavHost
import com.jesus.wuwacompanion.ui.theme.WuWaTheme

/** Única Activity: instala el splash del sistema y delega todo en [AppNavHost]. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WuWaTheme {
                AppNavHost()
            }
        }
    }
}
