package com.example.waterintake.presentation.screens.logintake

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.waterintake.presentation.components.buttons.AppBackButton
import com.example.waterintake.presentation.components.buttons.AppPrimaryButton
import com.example.waterintake.presentation.components.inputs.AppTextField
import com.example.waterintake.presentation.util.DateFormatter
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LogIntakeScreen(
    onNavigateBack: () -> Unit,
    viewModel: LogIntakeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                LogIntakeEffect.GoBack -> onNavigateBack()
            }
        }
    }

    LogIntakeContent(
        state = state,
        onVolumeChanged = { viewModel.onEvent(LogIntakeEvent.VolumeChanged(it)) },
        onSubmit = { viewModel.onEvent(LogIntakeEvent.Submit) },
        onBack = { viewModel.onEvent(LogIntakeEvent.NavigateBack) }
    )
}

@Composable
private fun LogIntakeContent(
    state: LogIntakeState,
    onVolumeChanged: (String) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
        ) {
            // Top bar
            AppBackButton(onClick = onBack)

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Log Water Intake",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(Modifier.height(32.dp))

            // Volume input
            AppTextField(
                value = state.volumeInput,
                onValueChange = onVolumeChanged,
                label = "Amount (${state.unit.symbol})",
                isError = state.volumeError != null,
                errorMessage = state.volumeError,
                keyboardType = KeyboardType.Decimal,
                modifier = Modifier.fillMaxWidth(),
                placeholder = "e.g. 250"
            )

            Spacer(Modifier.height(24.dp))

            // Timestamp (read-only)
            Text(
                text = "Time",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = DateFormatter.formatTimestamp(state.timestampMs),
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(Modifier.weight(1f))

            // Save button
            AppPrimaryButton(
                text = "Save",
                onClick = onSubmit,
                isLoading = state.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            )
        }
    }
}
