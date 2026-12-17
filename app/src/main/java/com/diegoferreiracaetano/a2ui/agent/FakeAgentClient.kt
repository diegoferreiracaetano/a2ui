package com.diegoferreiracaetano.a2ui.agent

import android.util.Log
import androidx.a2ui.model.protocol.A2uiClientEventMessage
import androidx.a2ui.model.protocol.A2uiClientToServerMessage
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import org.json.JSONObject

class FakeAgentClient : AgentClient {
    private val channel = Channel<String>(Channel.UNLIMITED)
    override val messages: Flow<String> = channel.receiveAsFlow()

    override suspend fun ask(prompt: String) {
        channel.send(CREATE_SURFACE)
        delay(800) // simulates the model thinking
        updateData("/trip", TRIP)
        updateData("/seats", SEATS)
        channel.send(TRIP_SCREEN)
    }

    override suspend fun send(event: A2uiClientToServerMessage) {
        Log.d("AgentClient", event.toPayload())
        if (event !is A2uiClientEventMessage) return
        delay(800) // simulates the request
        when (event.type) {
            "change_seat" -> channel.send(SEATS_SCREEN)
            "select_seat" -> {
                val seat = event.context["seat"] as? String ?: return
                updateData("/trip/seat", seat)
                channel.send(TRIP_SCREEN)
            }
            "check_in" -> {
                val bags = if (event.context["extraBag"] == true) "2 x 23 kg" else "1 x 23 kg"
                updateData("/trip/bags", bags)
                channel.send(BOARDING_SCREEN)
            }
        }
    }

    private suspend fun updateData(path: String, value: Any) {
        val update = mapOf("surfaceId" to "trip", "path" to path, "value" to value)
        channel.send(JSONObject(mapOf("version" to "v0.9.1", "updateDataModel" to update)).toString())
    }

    private companion object {
        val TRIP = mapOf(
            "id" to "TRIP-8210", "origin" to "GRU", "destination" to "LIS",
            "departure" to "Thu, Dec 17 · 10:25 PM", "boarding" to "9:40 PM",
            "gate" to "B12", "seat" to "14C", "status" to "On time",
            "extraBag" to false, "bags" to "1 x 23 kg",
        )

        val SEATS = listOf(
            mapOf("code" to "12A", "details" to "Window", "price" to "Free"),
            mapOf("code" to "15D", "details" to "Aisle", "price" to "Free"),
            mapOf("code" to "3F", "details" to "Window, extra legroom", "price" to "+ 45 USD"),
        )

        val CREATE_SURFACE = """
            {"version":"v0.9.1","createSurface":{"surfaceId":"trip",
            "catalogId":"myapp://catalogs/trips/v1"}}
        """.trimIndent()

        val TRIP_SCREEN = """
            {"version":"v0.9.1","updateComponents":{"surfaceId":"trip","components":[
            {"id":"root","component":"Column","children":["card","bag","change","checkin"]},
            {"id":"card","component":"TripCard","origin":{"path":"/trip/origin"},
             "destination":{"path":"/trip/destination"},"departure":{"path":"/trip/departure"},
             "gate":{"path":"/trip/gate"},"seat":{"path":"/trip/seat"},
             "status":{"path":"/trip/status"}},
            {"id":"bag","component":"OptionToggle","label":"Add an extra bag",
             "checked":{"path":"/trip/extraBag"}},
            {"id":"change","component":"Button","label":"Change seat","style":"secondary",
             "action":{"event":{"name":"change_seat","context":{"tripId":{"path":"/trip/id"}}}}},
            {"id":"checkin","component":"Button","label":"Check in","style":"primary",
             "action":{"event":{"name":"check_in","context":{
              "tripId":{"path":"/trip/id"},"extraBag":{"path":"/trip/extraBag"}}}}}]}}
        """.trimIndent()

        val SEATS_SCREEN = """
            {"version":"v0.9.1","updateComponents":{"surfaceId":"trip","components":[
            {"id":"root","component":"Column","children":["seats_title","seats"]},
            {"id":"seats_title","component":"Title","text":"Choose your seat"},
            {"id":"seats","component":"Column",
             "children":{"path":"/seats","componentId":"seat"}},
            {"id":"seat","component":"SeatOption","code":{"path":"code"},
             "details":{"path":"details"},"price":{"path":"price"},
             "action":{"event":{"name":"select_seat","context":{"seat":{"path":"code"}}}}}]}}
        """.trimIndent()

        val BOARDING_SCREEN = """
            {"version":"v0.9.1","updateComponents":{"surfaceId":"trip","components":[
            {"id":"root","component":"Column","children":["done_title","pass"]},
            {"id":"done_title","component":"Title","text":"You're checked in"},
            {"id":"pass","component":"BoardingPass","origin":{"path":"/trip/origin"},
             "destination":{"path":"/trip/destination"},"gate":{"path":"/trip/gate"},
             "seat":{"path":"/trip/seat"},"boarding":{"path":"/trip/boarding"},
             "bags":{"path":"/trip/bags"}}]}}
        """.trimIndent()
    }
}