package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.project.data.Worker
import com.example.project.data.Skill

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkerListScreen(
    workers: List<Worker>,
    onWorkerClick: (Worker) -> Unit,
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedSkill by remember { mutableStateOf<Skill?>(null) }

    val filteredWorkers = workers.filter { worker ->
        (selectedSkill == null || worker.skill == selectedSkill) &&
        (searchQuery.isEmpty() || worker.name.contains(searchQuery, ignoreCase = true))
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Skilled Workers") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Search workers...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true
            )

            // Skill Filter
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedSkill == null,
                        onClick = { selectedSkill = null },
                        label = { Text("All") }
                    )
                }
                items(Skill.entries) { skill ->
                    FilterChip(
                        selected = selectedSkill == skill,
                        onClick = { selectedSkill = skill },
                        label = { Text(skill.name) }
                    )
                }
            }

            // Workers List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredWorkers) { worker ->
                    WorkerItem(worker = worker, onClick = { onWorkerClick(worker) })
                }
            }
        }
    }
}

@Composable
fun WorkerItem(worker: Worker, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = worker.name, style = MaterialTheme.typography.titleLarge)
                Surface(
                    color = if (worker.availability) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer,
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = if (worker.availability) "Available" else "Busy",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
            Text(text = worker.skill.name, style = MaterialTheme.typography.bodyMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Exp: ${worker.experienceYears} years")
                Text(text = "Wage: ₹${worker.dailyWage}/day", color = MaterialTheme.colorScheme.primary)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Rating: ${worker.rating} ⭐ (${worker.reviewCount} reviews)")
            }
        }
    }
}
