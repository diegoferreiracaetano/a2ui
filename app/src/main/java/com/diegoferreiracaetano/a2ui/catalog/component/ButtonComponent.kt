package com.diegoferreiracaetano.a2ui.catalog.component

import androidx.a2ui.compose.runtime.A2uiComponentProperties
import androidx.a2ui.compose.runtime.A2uiComponentScope
import androidx.a2ui.compose.runtime.A2uiProperty
import androidx.a2ui.compose.ui.A2uiComponent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.diegoferreiracaetano.a2ui.ui.component.ActionButton

object ButtonComponent : A2uiComponent {
    private val label = A2uiProperty.dynamicString("label", required = true)
    private val style = A2uiProperty.stringEnum("style", enumValues = listOf("primary", "secondary"))
    private val action = A2uiProperty.action("action", required = true)
    override val name = "Button"
    override val description = "Button that fires an action to the agent"
    override val properties = listOf(label, style, action)

    @Composable
    override fun A2uiComponentScope.Content(properties: A2uiComponentProperties, modifier: Modifier) {
        val onTap = properties[action]
        ActionButton(
            label = properties.bind(label).orEmpty(),
            primary = properties[style] != "secondary",
            onClick = { onTap?.let { dispatchAction(it) } },
            modifier = modifier,
        )
    }
}
