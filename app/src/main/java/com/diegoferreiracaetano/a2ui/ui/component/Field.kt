package com.diegoferreiracaetano.a2ui.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.diegoferreiracaetano.a2ui.ui.theme.MutedColor

@Composable
internal fun Field(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MutedColor)
        Text(value, fontWeight = FontWeight.Bold)
    }
}
