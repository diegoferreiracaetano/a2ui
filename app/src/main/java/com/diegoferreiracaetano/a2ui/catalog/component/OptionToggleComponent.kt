package com.diegoferreiracaetano.a2ui.catalog.component

import androidx.a2ui.compose.runtime.A2uiComponentProperties
import androidx.a2ui.compose.runtime.A2uiComponentScope
import androidx.a2ui.compose.runtime.A2uiProperty
import androidx.a2ui.compose.ui.A2uiComponent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.diegoferreiracaetano.a2ui.ui.component.OptionToggle

object OptionToggleComponent : A2uiComponent {
    private val label = A2uiProperty.dynamicString("label", required = true)
    private val checked = A2uiProperty.dynamicBoolean("checked")
    override val name = "OptionToggle"
    override val description = "Optional extra; writes to the data model"
    override val properties = listOf(label, checked)

    @Composable
    override fun A2uiComponentScope.Content(properties: A2uiComponentProperties, modifier: Modifier) {
        OptionToggle(
            label = properties.bind(label).orEmpty(),
            checked = properties.bind(checked) == true,
            onCheckedChange = properties.bindUpdater(checked), // null = read-only
            modifier = modifier,
        )
    }
}
