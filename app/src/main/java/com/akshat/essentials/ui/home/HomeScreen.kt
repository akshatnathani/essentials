package com.akshat.essentials.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val defaultLists = listOf("Watchlist", "Shopping", "Places", "Reminders", "Research", "Inbox")

@Composable
fun HomeScreen() {
    Scaffold { padding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            color = MaterialTheme.colorScheme.background,
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Essentials", style = MaterialTheme.typography.headlineMedium)
                Text("Offline screenshot intelligence", style = MaterialTheme.typography.bodyMedium)
                LazyColumn(
                    contentPadding = PaddingValues(top = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(defaultLists) { name ->
                        Text(name, style = MaterialTheme.typography.titleLarge)
                    }
                }
            }
        }
    }
}

