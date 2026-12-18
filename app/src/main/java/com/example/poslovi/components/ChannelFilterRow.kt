package com.example.poslovi.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.poslovi.model.JobChannel

@Composable
fun ChannelFilterRow(
    selectedChannel: JobChannel?,
    onChannelSelected: (JobChannel?) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            FilterChip(
                selected = selectedChannel == null,
                onClick = { onChannelSelected(null) },
                label = { Text("Svi") }
            )
        }
        items(JobChannel.entries) { channel ->
            FilterChip(
                selected = selectedChannel == channel,
                onClick = { onChannelSelected(channel) },
                label = { Text(channel.label) }
            )
        }
    }
}
