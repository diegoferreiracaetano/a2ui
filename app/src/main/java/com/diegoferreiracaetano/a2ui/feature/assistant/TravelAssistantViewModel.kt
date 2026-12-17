package com.diegoferreiracaetano.a2ui.feature.assistant

import androidx.a2ui.compose.runtime.A2uiMessageParser
import androidx.a2ui.compose.runtime.A2uiMessageProcessor
import androidx.a2ui.model.processor.A2uiSurfaceModel
import androidx.a2ui.model.processor.processInput
import androidx.a2ui.model.protocol.A2uiClientEventMessage
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.diegoferreiracaetano.a2ui.agent.AgentClient
import com.diegoferreiracaetano.a2ui.catalog.TripCatalogV1
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class TravelAssistantViewModel(private val agent: AgentClient) : ViewModel() {
    private val parser = A2uiMessageParser()
    private val processor = A2uiMessageProcessor(catalogs = listOf(TripCatalogV1))

    val surfaces: StateFlow<List<A2uiSurfaceModel>> = processor.activeSurfaces

    private val _toasts = Channel<String>(Channel.BUFFERED)
    val toasts = _toasts.receiveAsFlow()

    init {
        viewModelScope.launch(Dispatchers.Default) { processor.collectMessages() }

        // app -> agent
        viewModelScope.launch(start = CoroutineStart.UNDISPATCHED) {
            processor.outboundEvents.collect { event ->
                if (event is A2uiClientEventMessage) showProgress(event)
                agent.send(event)
            }
        }

        // agent -> app
        viewModelScope.launch {
            agent.messages.collect { processor.processInput(parser, it) }
        }
    }

    fun ask(prompt: String) {
        viewModelScope.launch { agent.ask(prompt) }
    }

    private suspend fun showProgress(event: A2uiClientEventMessage) {
        when (event.type) {
            "change_seat" -> _toasts.send("Looking for seats…")
            "select_seat" -> _toasts.send("Saving seat ${event.context["seat"]}…")
            "check_in" -> _toasts.send("Checking you in…")
        }
    }
}