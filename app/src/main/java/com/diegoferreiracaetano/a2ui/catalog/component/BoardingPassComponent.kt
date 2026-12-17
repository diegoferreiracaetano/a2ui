package com.diegoferreiracaetano.a2ui.catalog.component

import androidx.a2ui.compose.runtime.A2uiComponentProperties
import androidx.a2ui.compose.runtime.A2uiComponentScope
import androidx.a2ui.compose.runtime.A2uiProperty
import androidx.a2ui.compose.ui.A2uiComponent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.diegoferreiracaetano.a2ui.ui.component.BoardingPass

object BoardingPassComponent : A2uiComponent {
    private val origin = A2uiProperty.dynamicString("origin", required = true)
    private val destination = A2uiProperty.dynamicString("destination", required = true)
    private val gate = A2uiProperty.dynamicString("gate", required = true)
    private val seat = A2uiProperty.dynamicString("seat", required = true)
    private val boarding = A2uiProperty.dynamicString("boarding", required = true)
    private val bags = A2uiProperty.dynamicString("bags", required = true)
    override val name = "BoardingPass"
    override val description = "Boarding pass, shown after check-in"
    override val properties = listOf(origin, destination, gate, seat, boarding, bags)

    @Composable
    override fun A2uiComponentScope.Content(properties: A2uiComponentProperties, modifier: Modifier) {
        BoardingPass(
            origin = properties.bind(origin).orEmpty(),
            destination = properties.bind(destination).orEmpty(),
            gate = properties.bind(gate).orEmpty(),
            seat = properties.bind(seat).orEmpty(),
            boarding = properties.bind(boarding).orEmpty(),
            bags = properties.bind(bags).orEmpty(),
            modifier = modifier,
        )
    }
}
