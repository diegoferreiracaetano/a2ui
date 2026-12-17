package com.diegoferreiracaetano.a2ui.agent

import android.util.Log
import com.diegoferreiracaetano.a2ui.BuildConfig

/** Uses Claude when ANTHROPIC_API_KEY is configured locally, otherwise the offline fake. */
fun createAgentClient(): AgentClient {
    val apiKey = BuildConfig.ANTHROPIC_API_KEY
    return if (apiKey.isNotBlank()) {
        Log.i("AgentClient", "Using Claude (${BuildConfig.ANTHROPIC_MODEL})")
        ClaudeAgentClient(apiKey, BuildConfig.ANTHROPIC_MODEL)
    } else {
        Log.i("AgentClient", "No ANTHROPIC_API_KEY set; using FakeAgentClient")
        FakeAgentClient()
    }
}
