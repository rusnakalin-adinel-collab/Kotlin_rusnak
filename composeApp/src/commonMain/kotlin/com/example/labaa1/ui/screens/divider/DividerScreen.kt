package com.example.labaa1.ui.screens.divider

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DividerScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("First Item")

        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

        Text("Second Item")

        HorizontalDivider(thickness = 2.dp, modifier = Modifier.padding(vertical = 16.dp))

        Text("Third Item")
    }
}