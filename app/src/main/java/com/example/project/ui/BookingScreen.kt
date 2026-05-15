package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.project.data.Worker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    worker: Worker,
    onBackClick: () -> Unit,
    onBookingConfirmed: () -> Unit
) {
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Book ${worker.name}") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = "Booking Details", style = MaterialTheme.typography.headlineSmall)
            
            OutlinedTextField(
                value = date,
                onValueChange = { date = it },
                label = { Text("Preferred Date (DD/MM/YYYY)") },
                modifier = Modifier.fillMaxWidth()
            )
            
            OutlinedTextField(
                value = time,
                onValueChange = { time = it },
                label = { Text("Preferred Time (e.g., 10:00 AM)") },
                modifier = Modifier.fillMaxWidth()
            )
            
            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("Service Address") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = onBookingConfirmed,
                modifier = Modifier.fillMaxWidth(),
                enabled = date.isNotBlank() && time.isNotBlank() && address.isNotBlank()
            ) {
                Text("Confirm Booking")
            }
        }
    }
}
