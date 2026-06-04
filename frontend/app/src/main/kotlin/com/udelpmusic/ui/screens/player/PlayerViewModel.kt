package com.udelpmusic.ui.screens.player

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.udelpmusic.data.local.TokenManager
import com.udelpmusic.data.remote.UdelpMusicApi
import com.udelpmusic.data.remote.models.SongResponse
import com.udelpmusic.ui.player.PlayerController
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class PlayerState {
    object Loading : PlayerState()
    data class Success(val song: SongResponse) : PlayerState()
    data class Error(val message: String) : PlayerState()
}

@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val api: UdelpMusicApi,
    private val tokenManager: TokenManager,
    val playerController: PlayerController,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow<PlayerState>(PlayerState.Loading)
    val state: StateFlow<PlayerState> = _state

    private val _isSaved = MutableStateFlow(false)
    val isSaved: StateFlow<Boolean> = _isSaved

    init {
        val songId = savedStateHandle.get<Long>("songId")
            ?: savedStateHandle.get<String>("songId")?.toLongOrNull()
            ?: 0L
        if (songId > 0L) loadSong(songId)
    }

    private fun loadSong(songId: Long) {
        viewModelScope.launch {
            try {
                val song = api.getSong(songId)
                _state.value = PlayerState.Success(song)
                playerController.play(song)
                checkIfSaved(songId)
            } catch (e: Exception) {
                _state.value = PlayerState.Error(e.message ?: "Error al cargar canción")
            }
        }
    }

    private fun checkIfSaved(songId: Long) {
        val userId = tokenManager.getUserId()
        if (userId == -1L) return
        viewModelScope.launch {
            try {
                _isSaved.value = api.isSaved(userId, songId)
            } catch (_: Exception) {}
        }
    }

    fun toggleSaved() {
        val userId = tokenManager.getUserId()
        val song = (state.value as? PlayerState.Success)?.song ?: return
        viewModelScope.launch {
            try {
                if (_isSaved.value) {
                    api.removeFromLibrary(userId, song.id)
                    _isSaved.value = false
                } else {
                    api.addToLibrary(userId, song.id)
                    _isSaved.value = true
                }
            } catch (_: Exception) {}
        }
    }
}
