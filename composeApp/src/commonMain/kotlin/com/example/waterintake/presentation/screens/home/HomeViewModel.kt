package com.example.waterintake.presentation.screens.home

import com.example.waterintake.domain.model.WaterUnit
import com.example.waterintake.domain.repository.SettingsRepository
import com.example.waterintake.domain.repository.WaterEntryRepository
import com.example.waterintake.domain.usecase.WaterUseCases
import com.example.waterintake.domain.util.DateUtils
import com.example.waterintake.presentation.mvi.BaseViewModel
import com.example.waterintake.presentation.mvi.UiEffect
import com.example.waterintake.presentation.mvi.UiEvent
import com.example.waterintake.presentation.mvi.UiState
import kotlinx.coroutines.flow.combine

data class HomeState(
    val todayTotalMl: Double = 0.0,
    val dailyGoalMl: Double = 2000.0,
    val progress: Float = 0f,
    val unit: WaterUnit = WaterUnit.ML,
    val isLoading: Boolean = false
) : UiState

sealed interface HomeEvent : UiEvent {
    data object LoadData : HomeEvent
    data object NavigateToLogIntake : HomeEvent
    data object NavigateToHistory : HomeEvent
    data object NavigateToSettings : HomeEvent
}


sealed interface HomeEffect : UiEffect {
    data object GoToLogIntake : HomeEffect
    data object GoToHistory : HomeEffect
    data object GoToSettings : HomeEffect
}

class HomeViewModel(
    private val waterEntryRepository: WaterEntryRepository,
    private val settingsRepository: SettingsRepository
) : BaseViewModel<HomeState, HomeEvent, HomeEffect>(HomeState()) {

    init {
        onEvent(HomeEvent.LoadData)
    }

    override fun handleEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.LoadData -> observeTodayData()
            HomeEvent.NavigateToLogIntake -> sendEffect(HomeEffect.GoToLogIntake)
            HomeEvent.NavigateToHistory -> sendEffect(HomeEffect.GoToHistory)
            HomeEvent.NavigateToSettings -> sendEffect(HomeEffect.GoToSettings)
        }
    }

    /**
     * Observes data changes for the current day by combining water intake entries,
     * the user's daily goal, and the preferred measurement unit.
     *
     * It calculates the total consumption and progress percentage for today,
     * updating the [HomeState] whenever any of the underlying data sources change.
     */
    private fun observeTodayData() {
        val start = DateUtils.startOfTodayMs()
        val end = DateUtils.endOfTodayMs()
        launch {
            combine(
                waterEntryRepository.getEntriesInRange(start, end),
                settingsRepository.observeDailyGoalMl(),
                settingsRepository.observeUnit()
            ) { entries, goal, unit ->
                val total = WaterUseCases.calculateTodayTotal(entries, start, end)
                val progress = WaterUseCases.calculateProgress(total, goal)
                Triple(total, goal, progress) to unit
            }.collect { (triple, unit) ->
                val (total, goal, progress) = triple
                updateState {
                    copy(todayTotalMl = total, dailyGoalMl = goal, progress = progress, unit = unit)
                }
            }
        }
    }
}
