package com.diegoferreiracaetano.a2ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.diegoferreiracaetano.a2ui.agent.createAgentClient
import com.diegoferreiracaetano.a2ui.feature.assistant.TravelAssistantScreen
import com.diegoferreiracaetano.a2ui.feature.assistant.TravelAssistantViewModel
import com.diegoferreiracaetano.a2ui.ui.theme.TripColorScheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT))
        setContent {
            MaterialTheme(colorScheme = TripColorScheme) {
                val assistant: TravelAssistantViewModel =
                    viewModel { TravelAssistantViewModel(createAgentClient()) }
                TravelAssistantScreen(assistant)
            }
        }
    }
}
