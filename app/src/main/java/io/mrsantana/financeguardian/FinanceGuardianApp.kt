package io.mrsantana.financeguardian

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import io.mrsantana.financeguardian.components.BottomNavigationBar
import io.mrsantana.financeguardian.navigation.NavGraph
import io.mrsantana.financeguardian.navigation.Routes
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinanceGuardianApp() {

    val navController = rememberNavController()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Finance Guardian")
                }
            )
        },
        bottomBar = {
            BottomNavigationBar(
                onDashboardClick = {
                    navController.navigate(Routes.DASHBOARD)
                },
                onCategoriesClick = {
                    navController.navigate(Routes.CATEGORIES)
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            NavGraph(
                navController = navController
            )
        }
    }
}