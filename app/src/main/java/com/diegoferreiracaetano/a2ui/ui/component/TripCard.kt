package com.diegoferreiracaetano.a2ui.ui.component

import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.diegoferreiracaetano.a2ui.ui.theme.InkColor
import com.diegoferreiracaetano.a2ui.ui.theme.MutedColor
import com.diegoferreiracaetano.a2ui.ui.theme.OkColor

@Composable
fun TripCard(
    origin: String,
    destination: String,
    departure: String,
    gate: String,
    seat: String,
    status: String,
    modifier: Modifier = Modifier,
) {
    HighlightedCard(modifier) {
        Route(origin, destination)
        SpacedRow {
            Text(departure, color = MutedColor)
            Text("Gate $gate", color = MutedColor)
        }
        HorizontalDivider(color = InkColor.copy(alpha = 0.12f))
        SpacedRow {
            Text("Seat $seat")
            Text(status, color = OkColor, fontWeight = FontWeight.Bold)
        }
    }
}

@Preview
@Composable
private fun TripCardPreview() {
    TripCard("GRU", "LIS", "Thu, Dec 17 · 10:25 PM", "B12", "14C", "On time")
}
