package com.example.labaa1

import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview

import com.example.labaa1.ui.screens.theme.AppTheme
import com.example.labaa1.ui.screens.AppNavigation

@Composable
@Preview
fun App() {
    AppTheme {
        AppNavigation()
    }
}