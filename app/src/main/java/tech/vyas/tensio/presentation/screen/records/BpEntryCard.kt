package tech.vyas.tensio.presentation.screen.records

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import tech.vyas.tensio.R
import tech.vyas.tensio.domain.model.BpEntry
import tech.vyas.tensio.presentation.ui.ThemedPreviews
import tech.vyas.tensio.presentation.ui.theme.TensioTheme
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

internal val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")

@Composable
internal fun BpEntryCard(entry: BpEntry, onDelete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = stringResource(R.string.bp_reading, entry.systolic, entry.diastolic),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = stringResource(R.string.pulse_reading, entry.pulse),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = entry.measuredAt.format(formatter),
                    style = MaterialTheme.typography.bodySmall
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = stringResource(R.string.cd_delete_entry)
                )
            }
        }
    }
}

@Suppress("MagicNumber")
private val previewEntry = BpEntry(
    systolic = 120,
    diastolic = 80,
    pulse = 72,
    measuredAt = LocalDateTime.of(2026, 3, 9, 8, 30)
)

@ThemedPreviews
@Composable
private fun BpEntryCardPreview() = TensioTheme {
    BpEntryCard(entry = previewEntry, onDelete = {})
}
