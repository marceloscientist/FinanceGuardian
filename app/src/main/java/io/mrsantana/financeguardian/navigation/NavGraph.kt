package io.mrsantana.financeguardian.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import io.mrsantana.financeguardian.screens.categories.CategoriesScreen
import io.mrsantana.financeguardian.screens.dashboard.DashboardScreen
import io.mrsantana.financeguardian.screens.details.CategoryDetailsScreen

@Composable
fun NavGraph(
    navController: NavHostController
) {

    NavHost(
        navController = navController,
        startDestination = Routes.DASHBOARD
    ) {

        composable(Routes.DASHBOARD) {
            DashboardScreen()
        }

        composable(Routes.CATEGORIES) {
            CategoriesScreen(
                onCategoryClick = { categoryId ->
                    navController.navigate(
                        "details/$categoryId"
                    )
                }
            )
        }

        composable(Routes.DETAILS_WITH_ID) { backStackEntry ->

            val categoryId =
                backStackEntry.arguments
                    ?.getString("categoryId")
                    ?.toIntOrNull()
                    ?: 1

            CategoryDetailsScreen(
                categoryId = categoryId
            )
        }

    }

}