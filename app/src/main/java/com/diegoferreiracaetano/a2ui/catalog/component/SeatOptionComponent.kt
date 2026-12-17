package com.diegoferreiracaetano.a2ui.catalog.component

import androidx.a2ui.compose.runtime.A2uiComponentProperties
import androidx.a2ui.compose.runtime.A2uiComponentScope
import androidx.a2ui.compose.runtime.A2uiProperty
import androidx.a2ui.compose.ui.A2uiComponent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.diegoferreiracaetano.a2ui.ui.component.SeatOption

object SeatOptionComponent : A2uiComponent {
    private val code = A2uiProperty.dynamicString("code", required = true)
    private val details = A2uiProperty.dynamicString("details", required = true)
    private val price = A2uiProperty.dynamicString("price", required = true)
    private val action = A2uiProperty.action("action", required = true)
    override val name = "SeatOption"
    override val description = "Seat the user can pick"
    override val properties = listOf(code, details, price, action)

    @Composable
    override fun A2uiComponentScope.Content(properties: A2uiComponentProperties, modifier: Modifier) {
        val onTap = properties[action]
        SeatOption(
            code = properties.bind(code).orEmpty(),
            details = properties.bind(details).orEmpty(),
            price = properties.bind(price).orEmpty(),
            onClick = { onTap?.let { dispatchAction(it) } },
            modifier = modifier,
        )
    }
}
