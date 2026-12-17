package com.diegoferreiracaetano.a2ui.ui.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import com.diegoferreiracaetano.a2ui.ui.theme.InkColor

/** Decorative: not a real boarding code. */
@Composable
internal fun Barcode() {
    val widths = listOf(3, 1, 1, 2, 2, 1, 4, 1, 1, 3)
    Canvas(Modifier.fillMaxWidth().height(56.dp)) {
        var x = 0f
        var i = 0
        while (x < size.width) {
            val barWidth = widths[i % widths.size] * 1.5.dp.toPx()
            if (i % 2 == 0) drawRect(InkColor, Offset(x, 0f), Size(barWidth, size.height))
            x += barWidth
            i++
        }
    }
}
