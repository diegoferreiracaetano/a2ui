package com.diegoferreiracaetano.a2ui.agent

import androidx.a2ui.model.protocol.A2uiClientErrorMessage
import androidx.a2ui.model.protocol.A2uiClientEventMessage
import androidx.a2ui.model.protocol.A2uiClientToServerMessage
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import org.json.JSONObject

fun A2uiClientToServerMessage.toPayload(): String {
    val body: Pair<String, Map<String, Any?>> = when (this) {
        is A2uiClientEventMessage -> "action" to mapOf<String, Any?>(
            "name" to type,
            "surfaceId" to surfaceId,
            "sourceComponentId" to componentId,
            "timestamp" to timestamp.toIsoUtc(),
            "context" to context,
        )
        is A2uiClientErrorMessage -> "error" to (mapOf<String, Any?>(
            "code" to code,
            "surfaceId" to surfaceId,
            "message" to message,
        ) + context)
    }
    return JSONObject(mapOf("version" to "v0.9.1", body)).toString()
}

private fun Long.toIsoUtc(): String =
    SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US)
        .apply { timeZone = TimeZone.getTimeZone("UTC") }
        .format(Date(this))
