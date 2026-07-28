package com.warehub.wms

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.warehub.wms.core.ui.theme.WmsTheme
import com.warehub.wms.navigation.NavGraph
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()          // must be called before super.onCreate()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WmsTheme {
                NavGraph()
            }
        }
    }
}
