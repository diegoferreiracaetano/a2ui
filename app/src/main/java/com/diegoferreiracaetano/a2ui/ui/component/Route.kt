package com.diegoferreiracaetano.a2ui.ui.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.diegoferreiracaetano.a2ui.ui.theme.OkColor

@Composable
internal fun Route(origin: String, destination: String) {
    val style = MaterialTheme.typography.headlineLarge
    SpacedRow {
        Text(origin, style = style, fontWeight = FontWeight.Bold)
        Text("→", style = style, color = OkColor)
        Text(destination, style = style, fontWeight = FontWeight.Bold)
    }
}
