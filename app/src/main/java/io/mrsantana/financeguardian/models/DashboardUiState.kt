package io.mrsantana.financeguardian.models

data class DashboardUiState(
    val financialHealthScore: Int = 0,
    val financialRiskScore: Int = 0,

    val stage: FinancialStage = FinancialStage.RECOVERY,

    val monthlyIncome: Double = 0.0,

    val emergencyFundCurrent: Double = 0.0,
    val emergencyFundGoal: Double = 0.0,

    val essentialExpenses: Double = 0.0,
    val importantExpenses: Double = 0.0,
    val optionalExpenses: Double = 0.0,

    val weeklyTip: String = ""
)