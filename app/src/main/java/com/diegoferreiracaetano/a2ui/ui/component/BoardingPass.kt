package com.diegoferreiracaetano.a2ui.ui.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.diegoferreiracaetano.a2ui.ui.theme.OkColor

@Composable
fun BoardingPass(
    origin: String,
    destination: String,
    gate: String,
    seat: String,
    boarding: String,
    bags: String,
    modifier: Modifier = Modifier,
) {
    HighlightedCard(modifier) {
        Text("BOARDING PASS", color = OkColor, fontWeight = FontWeight.Bold)
        Route(origin, destination)
        SpacedRow {
            Field("Gate", gate)
            Field("Seat", seat)
            Field("Boarding", boarding)
        }
        Field("Bags", bags)
        Barcode()
    }
}

@Preview
@Composable
private fun BoardingPassPreview() {
    BoardingPass("GRU", "LIS", "B12", "3F", "9:40 PM", "2 x 23 kg")
}
