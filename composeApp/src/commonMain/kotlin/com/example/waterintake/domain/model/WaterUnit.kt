package com.example.waterintake.domain.model

enum class WaterUnit(val symbol: String, val mlPerUnit: Double) {
    ML("ml", 1.0),
    OZ("oz", 29.5735)
}
