package com.diegoferreiracaetano.a2ui.agent

import android.util.Log
import androidx.a2ui.model.protocol.A2uiClientEventMessage
import androidx.a2ui.model.protocol.A2uiClientToServerMessage
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.messages.MessageCreateParams
import com.anthropic.models.messages.OutputConfig
import com.anthropic.models.messages.StopReason
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

/**
 * Talks to the Claude API and turns each reply into A2UI messages.
 *
 * The API key is read from `local.properties` or the environment at build time. Do not ship an
 * app with a key inside it: for production, call your own backend, which holds the key.
 */
class ClaudeAgentClient(
    apiKey: String,
    private val model: String,
) : AgentClient {
    private val client = AnthropicOkHttpClient.builder().apiKey(apiKey).build()
    private val channel = Channel<String>(Channel.UNLIMITED)
    private val turns = mutableListOf<Turn>()
    private val lock = Mutex()
    private var surfaceCreated = false

    override val messages: Flow<String> = channel.receiveAsFlow()

    override suspend fun ask(prompt: String) = respond("User request: $prompt")

    override suspend fun send(event: A2uiClientToServerMessage) {
        val payload = event.toPayload()
        Log.d(TAG, payload)
        if (event is A2uiClientEventMessage) respond("UI event: $payload")
    }

    private suspend fun respond(userText: String) = lock.withLock {
        val snapshot = turns + Turn(Role.USER, userText)
        try {
            val reply = withContext(Dispatchers.IO) { complete(snapshot) }
            val parsed = parse(reply)
            turns += Turn(Role.USER, userText)
            turns += Turn(Role.ASSISTANT, reply)
            parsed.forEach { emit(it) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Agent call failed", e)
            showError(e.message ?: e.javaClass.simpleName)
        }
    }

    private fun complete(history: List<Turn>): String {
        val params = MessageCreateParams.builder()
            .model(model)
            .maxTokens(16000L)
            .system(AgentPrompt.SYSTEM)
            .outputConfig(OutputConfig.builder().effort(OutputConfig.Effort.LOW).build())
            .apply {
                history.forEach {
                    when (it.role) {
                        Role.USER -> addUserMessage(it.text)
                        Role.ASSISTANT -> addAssistantMessage(it.text)
                    }
                }
            }
            .build()

        val response = client.messages().create(params)
        if (response.stopReason().orElse(null) == StopReason.REFUSAL) {
            error("The model declined this request")
        }
        return response.content().mapNotNull { it.text().orElse(null)?.text() }.joinToString("")
    }

    private fun parse(reply: String): List<String> {
        val json = reply.trim()
            .removePrefix("```json").removePrefix("```")
            .removeSuffix("```")
            .trim()
        val array = JSONArray(json)
        return List(array.length()) { array.getJSONObject(it).toString() }
    }

    private suspend fun emit(message: String) {
        if (message.contains("\"createSurface\"")) surfaceCreated = true
        channel.send(message)
    }

    private suspend fun showError(reason: String) {
        if (!surfaceCreated) {
            val create = mapOf("surfaceId" to "trip", "catalogId" to CATALOG_ID)
            emit(JSONObject(mapOf("version" to VERSION, "createSurface" to create)).toString())
        }
        val components = listOf(
            mapOf("id" to "root", "component" to "Column", "children" to listOf("error")),
            mapOf("id" to "error", "component" to "Title", "text" to "Couldn't reach the agent: $reason"),
        )
        val update = mapOf("surfaceId" to "trip", "components" to components)
        emit(JSONObject(mapOf("version" to VERSION, "updateComponents" to update)).toString())
    }

    private enum class Role { USER, ASSISTANT }

    private data class Turn(val role: Role, val text: String)

    private companion object {
        const val TAG = "AgentClient"
        const val VERSION = "v0.9.1"
        const val CATALOG_ID = "myapp://catalogs/trips/v1"
    }
}
