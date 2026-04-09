package com.example.waterintake.presentation.screens.history

import com.example.waterintake.domain.model.WaterEntry
import com.example.waterintake.domain.model.WaterUnit
import com.example.waterintake.domain.repository.SettingsRepository
import com.example.waterintake.domain.repository.WaterEntryRepository
import com.example.waterintake.domain.usecase.WaterUseCases
import com.example.waterintake.presentation.mvi.BaseViewModel
import com.example.waterintake.presentation.mvi.UiEffect
import com.example.waterintake.presentation.mvi.UiEvent
import com.example.waterintake.presentation.mvi.UiState
import kotlinx.coroutines.flow.combine


data class HistoryState(
    val entries: List<WaterEntry> = emptyList(),
    val unit: WaterUnit = WaterUnit.ML,
    val isLoading: Boolean = true
) : UiState

sealed interface HistoryEvent : UiEvent {
    data object LoadEntries : HistoryEvent
    data class EntryClicked(val entryId: Long) : HistoryEvent
    data object NavigateBack : HistoryEvent
}

sealed interface HistoryEffect : UiEffect {
    data class GoToDetail(val entryId: Long) : HistoryEffect
    data object GoBack : HistoryEffect
}

class HistoryViewModel(
    private val waterEntryRepository: WaterEntryRepository,
    private val settingsRepository: SettingsRepository
) : BaseViewModel<HistoryState, HistoryEvent, HistoryEffect>(HistoryState()) {

    init {
        onEvent(HistoryEvent.LoadEntries)
    }

    override fun handleEvent(event: HistoryEvent) {
        when (event) {
            HistoryEvent.LoadEntries -> observeEntries()
            is HistoryEvent.EntryClicked -> sendEffect(HistoryEffect.GoToDetail(event.entryId))
            HistoryEvent.NavigateBack -> sendEffect(HistoryEffect.GoBack)
        }
    }

    private fun observeEntries() {
        launch {
            combine(
                waterEntryRepository.getAllEntries(),
                settingsRepository.observeUnit()
            ) { entries, unit ->
                WaterUseCases.sortEntries(entries) to unit
            }.collect { (sorted, unit) ->
                updateState { copy(entries = sorted, unit = unit, isLoading = false) }
            }
        }
    }
}
