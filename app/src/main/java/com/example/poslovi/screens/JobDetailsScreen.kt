package com.example.poslovi.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.poslovi.components.ScoreBar
import com.example.poslovi.model.Job

@Composable
fun JobDetailsScreen(job: Job, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = onBack) {
            Text(text = "Natrag")
        }

        Text(text = job.title, style = MaterialTheme.typography.headlineMedium)
        Text(
            text = "${job.employer} · ${job.city}",
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = "Plaća: ${job.payText} · ${job.travelMinutes} min od doma",
            style = MaterialTheme.typography.bodyLarge
        )

        ScoreBar(score = job.score)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = job.isApplied.value,
                onCheckedChange = { newValue -> job.isApplied.value = newValue }
            )
            Text(text = "Prijavljeno", style = MaterialTheme.typography.bodyLarge)
        }

        Text(text = "Način prijave: ${job.channel.label}", style = MaterialTheme.typography.bodyLarge)

        Text(text = "Opis oglasa", style = MaterialTheme.typography.titleMedium)
        Text(text = job.description, style = MaterialTheme.typography.bodyLarge)
    }
}
