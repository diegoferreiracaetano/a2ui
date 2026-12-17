package com.diegoferreiracaetano.a2ui.catalog.component

import androidx.a2ui.compose.runtime.A2uiComponentProperties
import androidx.a2ui.compose.runtime.A2uiComponentScope
import androidx.a2ui.compose.runtime.A2uiProperty
import androidx.a2ui.compose.ui.A2uiComponent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.diegoferreiracaetano.a2ui.ui.component.TripCard

object TripCardComponent : A2uiComponent {
    private val origin = A2uiProperty.dynamicString("origin", required = true)
    private val destination = A2uiProperty.dynamicString("destination", required = true)
    private val departure = A2uiProperty.dynamicString("departure", required = true)
    private val gate = A2uiProperty.dynamicString("gate", required = true)
    private val seat = A2uiProperty.dynamicString("seat", required = true)
    private val status = A2uiProperty.dynamicString("status", required = true)
    override val name = "TripCard"
    override val description = "Flight summary"
    override val properties = listOf(origin, destination, departure, gate, seat, status)

    @Composable
    override fun A2uiComponentScope.Content(properties: A2uiComponentProperties, modifier: Modifier) {
        TripCard(
            origin = properties.bind(origin).orEmpty(),
            destination = properties.bind(destination).orEmpty(),
            departure = properties.bind(departure).orEmpty(),
            gate = properties.bind(gate).orEmpty(),
            seat = properties.bind(seat).orEmpty(),
            status = properties.bind(status).orEmpty(),
            modifier = modifier,
        )
    }
}
