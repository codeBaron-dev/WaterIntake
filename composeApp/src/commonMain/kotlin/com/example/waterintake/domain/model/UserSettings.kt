package com.example.waterintake.domain.model

data class UserSettings(
    val dailyGoalMl: Double = 2000.0,
    val unit: WaterUnit = WaterUnit.ML,
    val isLargeText: Boolean = false
)
