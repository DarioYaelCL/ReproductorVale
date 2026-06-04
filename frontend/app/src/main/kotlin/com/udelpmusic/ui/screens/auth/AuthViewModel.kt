package com.udelpmusic.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.udelpmusic.data.local.TokenManager
import com.udelpmusic.data.remote.UdelpMusicApi
import com.udelpmusic.data.remote.models.LoginRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import com.udelpmusic.data.remote.models.RegisterRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object Success : AuthState()
    data class Error(val message: String) : AuthState()
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val api: UdelpMusicApi,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _state = MutableStateFlow<AuthState>(AuthState.Idle)
    val state: StateFlow<AuthState> = _state

    fun login(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            _state.value = AuthState.Error("¡Ey! No te puedes colar sin nombre y contraseña 😤")
            return
        }

        viewModelScope.launch {
            _state.value = AuthState.Loading
            try {
                val response = api.login(LoginRequest(username, password))
                tokenManager.saveToken(response.token)
                tokenManager.saveUserId(response.userId)
                _state.value = AuthState.Success
            } catch (e: Exception) {
                _state.value = AuthState.Error(
                    e.message ?: "Algo salió mal... ¿probaste apagar y encender? 🔌"
                )
            }
        }
    }

    fun register(username: String, email: String, password: String) {
        if (username.isBlank() || email.isBlank() || password.isBlank()) {
            _state.value = AuthState.Error("¡Ey! Faltan datos para crear tu cuenta 😤")
            return
        }

        viewModelScope.launch {
            _state.value = AuthState.Loading
            try {
                val response = api.register(RegisterRequest(username, email, password))
                tokenManager.saveToken(response.token)
                tokenManager.saveUserId(response.userId)
                _state.value = AuthState.Success
            } catch (e: Exception) {
                _state.value = AuthState.Error(
                    e.message ?: "Algo salió mal al registrarte... ¿probaste de nuevo? 🔌"
                )
            }
        }
    }
}
