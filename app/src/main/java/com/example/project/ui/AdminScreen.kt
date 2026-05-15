package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin Panel") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Management Dashboard", style = MaterialTheme.typography.headlineSmall)
            }
            item {
                AdminStatCard("Total Workers", "150")
            }
            item {
                AdminStatCard("Total Customers", "1,200")
            }
            item {
                AdminStatCard("Pending Verifications", "5")
            }
            item {
                AdminStatCard("Active Bookings", "45")
            }
            item {
                Button(onClick = { /* Manage Users */ }, modifier = Modifier.fillMaxWidth()) {
                    Text("Manage Users")
                }
            }
            item {
                Button(onClick = { /* Complaints */ }, modifier = Modifier.fillMaxWidth()) {
                    Text("Handle Complaints")
                }
            }
        }
    }
}

@Composable
fun AdminStatCard(label: String, value: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label)
            Text(text = value, style = MaterialTheme.typography.titleLarge)
        }
    }
}
