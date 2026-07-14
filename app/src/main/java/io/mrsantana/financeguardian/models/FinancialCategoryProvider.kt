package io.mrsantana.financeguardian.models

object FinancialCategoryProvider {

    val categories = listOf(

        FinancialCategory(
            id = 1,
            name = "Housing",
            monthlyCost = 1500.0,
            priority = FinancialPriority.ESSENTIAL,
            recommendation = "Keep housing costs within a healthy percentage of income."
        ),

        FinancialCategory(
            id = 2,
            name = "Food",
            monthlyCost = 800.0,
            priority = FinancialPriority.ESSENTIAL,
            recommendation = "Track spending and reduce waste."
        ),

        FinancialCategory(
            id = 3,
            name = "Healthcare",
            monthlyCost = 300.0,
            priority = FinancialPriority.ESSENTIAL,
            recommendation = "Protecting health prevents future expenses."
        ),

        FinancialCategory(
            id = 4,
            name = "Transportation",
            monthlyCost = 500.0,
            priority = FinancialPriority.IMPORTANT,
            recommendation = "Review transportation efficiency regularly."
        ),

        FinancialCategory(
            id = 5,
            name = "Education",
            monthlyCost = 250.0,
            priority = FinancialPriority.IMPORTANT,
            recommendation = "Learning often produces long-term returns."
        ),

        FinancialCategory(
            id = 6,
            name = "Family & Generosity",
            monthlyCost = 200.0,
            priority = FinancialPriority.IMPORTANT,
            recommendation = "Support others within a sustainable budget."
        ),

        FinancialCategory(
            id = 7,
            name = "Entertainment",
            monthlyCost = 180.0,
            priority = FinancialPriority.OPTIONAL,
            recommendation = "Enjoy consciously while pursuing financial goals."
        )
    )
}