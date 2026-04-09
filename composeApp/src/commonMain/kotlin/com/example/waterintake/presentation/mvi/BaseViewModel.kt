package com.example.waterintake.presentation.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * Base ViewModel implementing the MVI (Model-View-Intent) architecture pattern.
 *
 * @param State The UI state type that extends [UiState]
 * @param Event The UI event type that extends [UiEvent]
 * @param Effect The UI effect type that extends [UiEffect]
 *
 * Usage:
 * ```
 * class LoginViewModel(
 *     private val loginUseCase: LoginUseCase
 * ) : BaseViewModel<LoginState, LoginEvent, LoginEffect>(LoginState()) {
 *
 *     override fun handleEvent(event: LoginEvent) {
 *         when (event) {
 *             is LoginEvent.EmailChanged -> updateState { copy(email = event.email) }
 *             is LoginEvent.PasswordChanged -> updateState { copy(password = event.password) }
 *             is LoginEvent.LoginClicked -> performLogin()
 *         }
 *     }
 *
 *     private fun performLogin() {
 *         launchWithLoading {
 *             loginUseCase(state.value.email, state.value.password)
 *             sendEffect(LoginEffect.NavigateToHome)
 *         }
 *     }
 * }
 * ```
 */
abstract class BaseViewModel<State : UiState, Event : UiEvent, Effect : UiEffect>(
    initialState: State
) : ViewModel() {

    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<State> = _state.asStateFlow()

    private val _effect = Channel<Effect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    private val _events = MutableSharedFlow<Event>(extraBufferCapacity = 64)

    init {
        viewModelScope.launch {
            _events.collect { event ->
                handleEvent(event)
            }
        }
    }

    /**
     * Current state value for quick access within the ViewModel.
     */
    protected val currentState: State
        get() = _state.value

    /**
     * Handle incoming UI events. Override this in your ViewModel.
     */
    protected abstract fun handleEvent(event: Event)

    /**
     * Dispatch an event to be processed by the ViewModel.
     * Call this from the UI layer.
     */
    fun onEvent(event: Event) {
        viewModelScope.launch {
            _events.emit(event)
        }
    }

    /**
     * Update the current state using a reducer function.
     */
    protected fun updateState(reducer: State.() -> State) {
        _state.value = _state.value.reducer()
    }

    /**
     * Set a completely new state.
     */
    protected fun setState(newState: State) {
        _state.value = newState
    }

    /**
     * Send a one-time effect to the UI layer.
     */
    protected fun sendEffect(effect: Effect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }

    /**
     * Launch a coroutine in the viewModelScope with error handling.
     */
    protected fun launch(
        onError: (Throwable) -> Unit = {},
        block: suspend () -> Unit
    ) {
        viewModelScope.launch {
            try {
                block()
            } catch (e: Exception) {
                onError(e)
            }
        }
    }

    /**
     * Launch a coroutine with automatic loading state management.
     * Requires the State to have isLoading property or handle it manually.
     */
    protected fun launchWithLoading(
        setLoading: (Boolean) -> Unit,
        onError: (Throwable) -> Unit = {},
        block: suspend () -> Unit
    ) {
        viewModelScope.launch {
            try {
                setLoading(true)
                block()
            } catch (e: Exception) {
                onError(e)
            } finally {
                setLoading(false)
            }
        }
    }
}
