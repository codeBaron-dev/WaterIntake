package com.example.waterintake.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.waterintake.domain.model.WaterEntry
import com.example.waterintake.domain.model.WaterUnit
import com.example.waterintake.presentation.util.DateFormatter
import kotlin.math.roundToInt

@Composable
fun WaterEntryListItem(
    entry: WaterEntry,
    unit: WaterUnit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val displayVolume = formatVolume(entry.volumeMl, unit)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.WaterDrop,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = displayVolume,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = DateFormatter.formatTimestamp(entry.timestampMs),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

fun formatVolume(volumeMl: Double, unit: WaterUnit): String {
    return if (unit == WaterUnit.ML) {
        "${volumeMl.roundToInt()} ml"
    } else {
        val oz = volumeMl / WaterUnit.OZ.mlPerUnit
        "${kotlin.math.round(oz * 10.0) / 10.0} oz"
    }
}
