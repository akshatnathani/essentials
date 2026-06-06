package com.akshat.essentials

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.content.ContextCompat
import com.akshat.essentials.service.ScreenshotForegroundService
import com.akshat.essentials.ui.home.HomeScreen
import com.akshat.essentials.ui.theme.EssentialsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ContextCompat.startForegroundService(
            this,
            Intent(this, ScreenshotForegroundService::class.java),
        )
        setContent {
            EssentialsTheme {
                HomeScreen()
            }
        }
    }
}

