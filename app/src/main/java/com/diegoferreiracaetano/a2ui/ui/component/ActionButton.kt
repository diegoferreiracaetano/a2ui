package com.diegoferreiracaetano.a2ui.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ActionButton(
    label: String,
    primary: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val buttonModifier = modifier.fillMaxWidth().height(56.dp)
    if (primary) {
        Button(onClick = onClick, modifier = buttonModifier) { Text(label) }
    } else {
        OutlinedButton(onClick = onClick, modifier = buttonModifier) { Text(label) }
    }
}
