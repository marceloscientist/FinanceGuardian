package io.mrsantana.financeguardian.models

data class FinancialCategory(
    val id: Int,
    val name: String,
    val monthlyCost: Double,
    val priority: FinancialPriority,
    val recommendation: String
)