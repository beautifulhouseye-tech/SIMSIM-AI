package com.simsim.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.simsim.ai.feature.dashboard.DashboardScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SimsimTheme { DashboardScreen() } }
    }
}

@Composable
private fun SimsimTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF20C997),
            secondary = Color(0xFF7BDCB5),
            background = Color(0xFF0B1110),
            surface = Color(0xFF141D1A)
        ),
        content = content
    )
}
