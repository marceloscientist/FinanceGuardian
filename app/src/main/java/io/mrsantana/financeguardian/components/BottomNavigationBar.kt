package io.mrsantana.financeguardian.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BottomNavigationBar(
    onDashboardClick: () -> Unit,
    onCategoriesClick: () -> Unit
) {

    NavigationBar {
        NavigationBarItem(
            selected = false,
            onClick = onDashboardClick,
            label = { Text("Dashboard") },
            icon = {}
        )
        NavigationBarItem(
            selected = false,
            onClick = onCategoriesClick,
            label = { Text("Budget") },
            icon = {}
        )
    }
}