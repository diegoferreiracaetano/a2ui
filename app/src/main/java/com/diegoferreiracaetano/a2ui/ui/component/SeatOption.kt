package com.diegoferreiracaetano.a2ui.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.diegoferreiracaetano.a2ui.ui.theme.CardColor
import com.diegoferreiracaetano.a2ui.ui.theme.InkColor
import com.diegoferreiracaetano.a2ui.ui.theme.MutedColor
import com.diegoferreiracaetano.a2ui.ui.theme.OkColor

@Composable
fun SeatOption(
    code: String,
    details: String,
    price: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = CardColor,
        contentColor = InkColor,
    ) {
        Row(
            Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(code, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(details, Modifier.weight(1f), color = MutedColor)
            Text(price, color = OkColor, fontWeight = FontWeight.Bold)
        }
    }
}
