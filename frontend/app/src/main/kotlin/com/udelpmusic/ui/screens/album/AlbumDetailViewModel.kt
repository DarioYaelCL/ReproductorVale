package com.udelpmusic.ui.screens.album

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.udelpmusic.data.remote.UdelpMusicApi
import com.udelpmusic.data.remote.models.SongResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AlbumDetailState {
    object Loading : AlbumDetailState()
    data class Success(val songs: List<SongResponse>) : AlbumDetailState()
    data class Error(val message: String) : AlbumDetailState()
}

@HiltViewModel
class AlbumDetailViewModel @Inject constructor(
    private val api: UdelpMusicApi,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow<AlbumDetailState>(AlbumDetailState.Loading)
    val state: StateFlow<AlbumDetailState> = _state

    init {
        val albumId = savedStateHandle.get<Long>("albumId")
            ?: savedStateHandle.get<String>("albumId")?.toLongOrNull()
        if (albumId != null) {
            loadSongs(albumId)
        } else {
            _state.value = AlbumDetailState.Error("Album ID no proporcionado")
        }
    }

    private fun loadSongs(albumId: Long) {
        viewModelScope.launch {
            _state.value = AlbumDetailState.Loading
            try {
                val response = api.getAlbumSongs(albumId)
                _state.value = AlbumDetailState.Success(response)
            } catch (e: Exception) {
                _state.value = AlbumDetailState.Error(e.message ?: "Error al cargar canciones")
            }
        }
    }
}
