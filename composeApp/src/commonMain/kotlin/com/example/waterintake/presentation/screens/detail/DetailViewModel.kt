package com.example.waterintake.presentation.screens.detail

import com.example.waterintake.domain.model.WaterEntry
import com.example.waterintake.domain.model.WaterUnit
import com.example.waterintake.domain.repository.SettingsRepository
import com.example.waterintake.domain.repository.WaterEntryRepository
import com.example.waterintake.presentation.mvi.BaseViewModel
import com.example.waterintake.presentation.mvi.UiEffect
import com.example.waterintake.presentation.mvi.UiEvent
import com.example.waterintake.presentation.mvi.UiState

data class DetailState(
    val entry: WaterEntry? = null,
    val unit: WaterUnit = WaterUnit.ML,
    val showDeleteDialog: Boolean = false,
    val isLoading: Boolean = false
) : UiState

sealed interface DetailEvent : UiEvent {
    data class LoadEntry(val entryId: Long) : DetailEvent
    data object ShowDeleteConfirmation : DetailEvent
    data object ConfirmDelete : DetailEvent
    data object DismissDeleteDialog : DetailEvent
    data object NavigateBack : DetailEvent
}

sealed interface DetailEffect : UiEffect {
    data object GoBack : DetailEffect
}

class DetailViewModel(
    private val waterEntryRepository: WaterEntryRepository,
    private val settingsRepository: SettingsRepository
) : BaseViewModel<DetailState, DetailEvent, DetailEffect>(DetailState()) {

    override fun handleEvent(event: DetailEvent) {
        when (event) {
            is DetailEvent.LoadEntry -> loadEntry(event.entryId)
            DetailEvent.ShowDeleteConfirmation -> updateState { copy(showDeleteDialog = true) }
            DetailEvent.ConfirmDelete -> deleteEntry()
            DetailEvent.DismissDeleteDialog -> updateState { copy(showDeleteDialog = false) }
            DetailEvent.NavigateBack -> sendEffect(DetailEffect.GoBack)
        }
    }

    private fun loadEntry(entryId: Long) {
        launch {
            val entry = waterEntryRepository.getEntryById(entryId)
            val unit = settingsRepository.getUnit()
            updateState { copy(entry = entry, unit = unit) }
        }
    }

    private fun deleteEntry() {
        val entryId = currentState.entry?.id ?: return
        launchWithLoading(
            setLoading = { loading -> updateState { copy(isLoading = loading) } }
        ) {
            waterEntryRepository.deleteEntry(entryId)
            sendEffect(DetailEffect.GoBack)
        }
    }
}
