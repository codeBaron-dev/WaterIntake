package com.example.waterintake.domain.model

sealed class ValidationResult {
    data class Success(val volumeMl: Double) : ValidationResult()
    data class Error(val message: String) : ValidationResult()
}
