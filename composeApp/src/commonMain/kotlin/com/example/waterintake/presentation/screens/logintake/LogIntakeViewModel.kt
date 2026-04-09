package com.example.waterintake.presentation.screens.logintake

import com.example.waterintake.domain.model.ValidationResult
import com.example.waterintake.domain.model.WaterUnit
import com.example.waterintake.domain.repository.SettingsRepository
import com.example.waterintake.domain.repository.WaterEntryRepository
import com.example.waterintake.domain.usecase.WaterUseCases
import com.example.waterintake.domain.util.DateUtils
import com.example.waterintake.presentation.mvi.BaseViewModel
import com.example.waterintake.presentation.mvi.UiEffect
import com.example.waterintake.presentation.mvi.UiEvent
import com.example.waterintake.presentation.mvi.UiState

data class LogIntakeState(
    val volumeInput: String = "",
    val volumeError: String? = null,
    val isLoading: Boolean = false,
    val unit: WaterUnit = WaterUnit.ML,
    val timestampMs: Long = DateUtils.nowMs()
) : UiState

sealed interface LogIntakeEvent : UiEvent {
    data class VolumeChanged(val input: String) : LogIntakeEvent
    data object Submit : LogIntakeEvent
    data object NavigateBack : LogIntakeEvent
}

sealed interface LogIntakeEffect : UiEffect {
    data object GoBack : LogIntakeEffect
}

class LogIntakeViewModel(
    private val waterEntryRepository: WaterEntryRepository,
    private val settingsRepository: SettingsRepository
) : BaseViewModel<LogIntakeState, LogIntakeEvent, LogIntakeEffect>(LogIntakeState()) {

    init {
        updateState { copy(unit = settingsRepository.getUnit()) }
    }

    override fun handleEvent(event: LogIntakeEvent) {
        when (event) {
            is LogIntakeEvent.VolumeChanged -> updateState {
                copy(volumeInput = event.input, volumeError = null)
            }
            LogIntakeEvent.Submit -> submitEntry()
            LogIntakeEvent.NavigateBack -> sendEffect(LogIntakeEffect.GoBack)
        }
    }

    private fun submitEntry() {
        val state = currentState
        when (val result = WaterUseCases.validateVolume(state.volumeInput, state.unit)) {
            is ValidationResult.Error -> updateState { copy(volumeError = result.message) }
            is ValidationResult.Success -> launchWithLoading(
                setLoading = { loading -> updateState { copy(isLoading = loading) } }
            ) {
                waterEntryRepository.addEntry(result.volumeMl, state.timestampMs)
                sendEffect(LogIntakeEffect.GoBack)
            }
        }
    }
}
