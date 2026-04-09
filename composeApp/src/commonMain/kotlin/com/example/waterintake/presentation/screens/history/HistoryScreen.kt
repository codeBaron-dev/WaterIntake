package com.example.waterintake.presentation.screens.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.waterintake.presentation.components.EmptyState
import com.example.waterintake.presentation.components.WaterEntryListItem
import com.example.waterintake.presentation.components.buttons.AppBackButton
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HistoryScreen(
    onNavigateToDetail: (Long) -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: HistoryViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                is HistoryEffect.GoToDetail -> onNavigateToDetail(effect.entryId)
                HistoryEffect.GoBack -> onNavigateBack()
            }
        }
    }

    HistoryContent(
        state = state,
        onEntryClicked = { viewModel.onEvent(HistoryEvent.EntryClicked(it)) },
        onBack = { viewModel.onEvent(HistoryEvent.NavigateBack) }
    )
}

@Composable
private fun HistoryContent(
    state: HistoryState,
    onEntryClicked: (Long) -> Unit,
    onBack: () -> Unit
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppBackButton(onClick = onBack)
                Text(
                    text = "History",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            if (!state.isLoading && state.entries.isEmpty()) {
                EmptyState(
                    title = "No entries yet",
                    description = "Log your first glass of water to see your history here."
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.entries, key = { it.id }) { entry ->
                        WaterEntryListItem(
                            entry = entry,
                            unit = state.unit,
                            onClick = { onEntryClicked(entry.id) }
                        )
                    }
                }
            }
        }
    }
}
