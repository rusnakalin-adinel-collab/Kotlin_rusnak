package com.example.labaa1.ui.screens.chips

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ChipsScreen() {
    var filterSelected by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AssistChip(
            onClick = { /* Дія */ },
            label = { Text("Assist chip") },
            leadingIcon = {
                Icon(Icons.Filled.Settings, contentDescription = null, Modifier.size(AssistChipDefaults.IconSize))
            }
        )

        FilterChip(
            selected = filterSelected,
            onClick = { filterSelected = !filterSelected },
            label = { Text("Filter chip") },
            leadingIcon = if (filterSelected) {
                { Icon(Icons.Filled.Done, contentDescription = "Done icon", Modifier.size(FilterChipDefaults.IconSize)) }
            } else null
        )

        InputChip(
            onClick = { /* Дія */ },
            label = { Text("Input chip") },
            selected = true,
            trailingIcon = { Icon(Icons.Filled.Done, contentDescription = null, Modifier.size(InputChipDefaults.AvatarSize)) }
        )

        SuggestionChip(
            onClick = { /* Дія */ },
            label = { Text("Suggestion chip") }
        )
    }
}