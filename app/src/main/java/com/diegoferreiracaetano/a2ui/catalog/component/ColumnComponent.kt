package com.diegoferreiracaetano.a2ui.catalog.component

import androidx.a2ui.compose.runtime.A2uiComponentProperties
import androidx.a2ui.compose.runtime.A2uiComponentScope
import androidx.a2ui.compose.runtime.A2uiComponentState
import androidx.a2ui.compose.runtime.A2uiProperty
import androidx.a2ui.compose.runtime.observeA2uiComponentState
import androidx.a2ui.compose.ui.A2uiComponent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

object ColumnComponent : A2uiComponent {
    private val children = A2uiProperty.childList("children", required = true)
    override val name = "Column"
    override val description = "Stacks its children vertically"
    override val properties = listOf(children)

    @Composable
    override fun A2uiComponentScope.Content(properties: A2uiComponentProperties, modifier: Modifier) {
        val references = properties.bindChildReferences(children) ?: return
        Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            references.forEach { reference ->
                key(reference.id, reference.baseDataPath) {
                    when (val state = observeA2uiComponentState(reference)) {
                        is A2uiComponentState.Loading -> CircularProgressIndicator()
                        is A2uiComponentState.Error -> Text("Failed to load")
                        is A2uiComponentState.Success -> A2uiComponent(state.component)
                    }
                }
            }
        }
    }
}
