package com.diegoferreiracaetano.a2ui.catalog.component

import androidx.a2ui.compose.runtime.A2uiComponentProperties
import androidx.a2ui.compose.runtime.A2uiComponentScope
import androidx.a2ui.compose.runtime.A2uiProperty
import androidx.a2ui.compose.ui.A2uiComponent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

object TitleComponent : A2uiComponent {
    private val text = A2uiProperty.dynamicString("text", required = true)
    override val name = "Title"
    override val description = "Screen title"
    override val properties = listOf(text)

    @Composable
    override fun A2uiComponentScope.Content(properties: A2uiComponentProperties, modifier: Modifier) {
        Text(properties.bind(text).orEmpty(), modifier, style = MaterialTheme.typography.titleLarge)
    }
}
