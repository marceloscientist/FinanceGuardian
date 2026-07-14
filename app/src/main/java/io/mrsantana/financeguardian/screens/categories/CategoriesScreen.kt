package io.mrsantana.financeguardian.screens.categories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.mrsantana.financeguardian.models.FinancialCategoryProvider
import io.mrsantana.financeguardian.models.FinancialPriority

@Composable
fun CategoriesScreen(
    onCategoryClick: (Int) -> Unit
) {

    Column {

        Text(
            text = "Budget Plan",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(FinancialCategoryProvider.categories) { category ->

                val priorityColor = when (category.priority) {
                    FinancialPriority.ESSENTIAL -> Color(0xFF2E7D32)
                    FinancialPriority.IMPORTANT -> Color(0xFFF9A825)
                    FinancialPriority.OPTIONAL -> Color(0xFFC62828)
                }

                Card(
                    onClick = {
                        onCategoryClick(category.id)
                    }
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(
                            text = category.name,
                            style = MaterialTheme.typography.titleSmall
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Text(
                                text = category.priority.name,
                                color = priorityColor
                            )

                            Text(
                                text = "$${category.monthlyCost.toInt()}"
                            )

                        }

                    }

                }

            }

        }

    }

}
