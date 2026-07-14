package io.mrsantana.financeguardian.screens.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.mrsantana.financeguardian.models.FinancialCategoryProvider
import io.mrsantana.financeguardian.models.FinancialPriority

@Composable
fun CategoryDetailsScreen(
    categoryId: Int
) {

    val category =
        FinancialCategoryProvider.categories
            .firstOrNull {
                it.id == categoryId
            }

    val priorityColor = when (category?.priority) {
        FinancialPriority.ESSENTIAL -> Color(0xFF2E7D32)
        FinancialPriority.IMPORTANT -> Color(0xFFF9A825)
        FinancialPriority.OPTIONAL -> Color(0xFFC62828)
        else -> Color.Gray
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = category?.name ?: "Unknown Item",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = category?.priority?.name ?: "",
            color = priorityColor,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = "$${category?.monthlyCost?.toInt()}/month",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Divider()

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(
            text = "Financial Recommendation",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = category?.recommendation ?: "",
            style = MaterialTheme.typography.bodyLarge
        )

    }
}