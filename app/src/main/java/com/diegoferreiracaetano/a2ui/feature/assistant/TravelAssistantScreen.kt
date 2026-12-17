package com.diegoferreiracaetano.a2ui.feature.assistant

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.a2ui.A2uiSurface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun TravelAssistantScreen(viewModel: TravelAssistantViewModel) {
    val surfaces by viewModel.surfaces.collectAsStateWithLifecycle()
    var input by rememberSaveable { mutableStateOf("Show me tomorrow's flight") }
    var question by rememberSaveable { mutableStateOf("") }

    val context = LocalContext.current
    LaunchedEffect(viewModel) {
        viewModel.toasts.collect { Toast.makeText(context, it, Toast.LENGTH_SHORT).show() }
    }

    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(Modifier.safeDrawingPadding().padding(16.dp)) {
            Text(
                "Travel assistant",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )

            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                if (question.isNotEmpty()) {
                    QuestionBubble(question, Modifier.align(Alignment.End))
                }
                surfaces.forEach { surface ->
                    key(surface.id) {
                        A2uiSurface(
                            surfaceModel = surface,
                            loadingContent = { CircularProgressIndicator(Modifier.padding(16.dp)) },
                            errorContent = { e -> Text("Couldn't build the answer: ${e.message}") },
                        )
                    }
                }
            }

            PromptInput(
                value = input,
                onValueChange = { input = it },
                onSend = {
                    val prompt = input
                    question = prompt
                    input = ""
                    viewModel.ask(prompt)
                },
                sendEnabled = input.isNotBlank() && surfaces.isEmpty(),
            )
        }
    }
}
