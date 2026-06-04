package com.udelpmusic.ui.screens.library

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.udelpmusic.data.local.TokenManager
import com.udelpmusic.data.remote.UdelpMusicApi
import com.udelpmusic.data.remote.models.SongResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class LibraryState {
    object Loading : LibraryState()
    data class Success(val songs: List<SongResponse>) : LibraryState()
    data class Error(val message: String) : LibraryState()
}

@HiltViewModel
class LibraryViewModel @Inject constructor(
    private val api: UdelpMusicApi,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _state = MutableStateFlow<LibraryState>(LibraryState.Loading)
    val state: StateFlow<LibraryState> = _state

    private val _loggedOut = MutableStateFlow(false)
    val loggedOut: StateFlow<Boolean> = _loggedOut

    init {
        loadLibrary()
    }

    fun loadLibrary() {
        val userId = tokenManager.getUserId()
        if (userId == -1L) {
            _state.value = LibraryState.Error("Sesión no válida")
            return
        }
        viewModelScope.launch {
            _state.value = LibraryState.Loading
            try {
                val songs = api.getSavedSongs(userId)
                _state.value = LibraryState.Success(songs)
            } catch (e: Exception) {
                _state.value = LibraryState.Error(e.message ?: "Error al cargar biblioteca")
            }
        }
    }

    fun removeFromLibrary(songId: Long) {
        val userId = tokenManager.getUserId()
        viewModelScope.launch {
            try {
                api.removeFromLibrary(userId, songId)
                loadLibrary()
            } catch (e: Exception) {
                // silent fail
            }
        }
    }

    fun logout() {
        tokenManager.clearAll()
        _loggedOut.value = true
    }
}
