package com.diegoferreiracaetano.a2ui.agent

import androidx.a2ui.model.protocol.A2uiClientToServerMessage
import kotlinx.coroutines.flow.Flow

/** Your app's network layer. It is not part of the A2UI library. */
interface AgentClient {
    val messages: Flow<String>                          // each item is one JSON message
    suspend fun ask(prompt: String)                     // what the user typed
    suspend fun send(event: A2uiClientToServerMessage)  // taps and errors
}
