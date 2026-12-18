package com.example.poslovi.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.poslovi.components.AppLogo
import com.example.poslovi.components.ChannelFilterRow
import com.example.poslovi.components.JobItem
import com.example.poslovi.components.SearchField
import com.example.poslovi.model.Job
import com.example.poslovi.model.JobChannel

@Composable
fun JobListScreen(
    jobs: List<Job>,
    onOpenDetails: (Job) -> Unit
) {
    var searchText by rememberSaveable { mutableStateOf("") }
    var selectedChannel by rememberSaveable { mutableStateOf<JobChannel?>(null) }

    val visibleJobs = jobs.filter { job ->
        val matchesSearch = job.title.contains(searchText.trim(), ignoreCase = true)
        val matchesChannel = selectedChannel == null || job.channel == selectedChannel
        matchesSearch && matchesChannel
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AppLogo()
            Text(text = "Poslovi", style = MaterialTheme.typography.headlineMedium)
        }

        SearchField(
            searchText = searchText,
            onSearchTextChange = { newText -> searchText = newText }
        )

        ChannelFilterRow(
            selectedChannel = selectedChannel,
            onChannelSelected = { newChannel -> selectedChannel = newChannel }
        )

        if (visibleJobs.isEmpty()) {
            Text(text = "Nema oglasa za ovu pretragu.", style = MaterialTheme.typography.bodyLarge)
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(visibleJobs, key = { job -> job.id }) { job ->
                JobItem(job = job, onClick = { onOpenDetails(job) })
            }
        }
    }
}
