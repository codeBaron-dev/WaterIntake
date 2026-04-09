package com.example.waterintake.presentation.screens.settings

import com.example.waterintake.domain.model.ValidationResult
import com.example.waterintake.domain.model.WaterUnit
import com.example.waterintake.domain.repository.SettingsRepository
import com.example.waterintake.domain.usecase.WaterUseCases
import com.example.waterintake.presentation.mvi.BaseViewModel
import com.example.waterintake.presentation.mvi.UiEffect
import com.example.waterintake.presentation.mvi.UiEvent
import com.example.waterintake.presentation.mvi.UiState

data class SettingsState(
    val dailyGoalInput: String = "2000",
    val dailyGoalError: String? = null,
    val unit: WaterUnit = WaterUnit.ML,
    val isLargeText: Boolean = false
) : UiState

sealed interface SettingsEvent : UiEvent {
    data object LoadSettings : SettingsEvent
    data class DailyGoalChanged(val input: String) : SettingsEvent
    data object SaveDailyGoal : SettingsEvent
    data class UnitChanged(val unit: WaterUnit) : SettingsEvent
    data class LargeTextChanged(val isLarge: Boolean) : SettingsEvent
    data object NavigateBack : SettingsEvent
}

sealed interface SettingsEffect : UiEffect {
    data object GoBack : SettingsEffect
    data class ShowMessage(val message: String) : SettingsEffect
}

class SettingsViewModel(
    private val settingsRepository: SettingsRepository
) : BaseViewModel<SettingsState, SettingsEvent, SettingsEffect>(SettingsState()) {

    init {
        onEvent(SettingsEvent.LoadSettings)
    }

    override fun handleEvent(event: SettingsEvent) {
        when (event) {
            SettingsEvent.LoadSettings -> loadSettings()
            is SettingsEvent.DailyGoalChanged -> updateState {
                copy(dailyGoalInput = event.input, dailyGoalError = null)
            }
            SettingsEvent.SaveDailyGoal -> saveDailyGoal()
            is SettingsEvent.UnitChanged -> {
                settingsRepository.setUnit(event.unit)
                updateState { copy(unit = event.unit) }
            }
            is SettingsEvent.LargeTextChanged -> {
                settingsRepository.setLargeText(event.isLarge)
                updateState { copy(isLargeText = event.isLarge) }
            }
            SettingsEvent.NavigateBack -> sendEffect(SettingsEffect.GoBack)
        }
    }

    private fun loadSettings() {
        val goal = settingsRepository.getDailyGoalMl()
        val unit = settingsRepository.getUnit()
        val largText = settingsRepository.isLargeText()
        updateState {
            copy(
                dailyGoalInput = goal.toInt().toString(),
                unit = unit,
                isLargeText = largText
            )
        }
    }

    private fun saveDailyGoal() {
        when (val result = WaterUseCases.validateVolume(currentState.dailyGoalInput, WaterUnit.ML)) {
            is ValidationResult.Error -> updateState { copy(dailyGoalError = result.message) }
            is ValidationResult.Success -> {
                settingsRepository.setDailyGoalMl(result.volumeMl)
                sendEffect(SettingsEffect.ShowMessage("Goal saved"))
            }
        }
    }
}
