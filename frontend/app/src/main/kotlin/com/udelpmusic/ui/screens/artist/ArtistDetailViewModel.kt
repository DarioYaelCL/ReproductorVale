package com.udelpmusic.ui.screens.artist

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.udelpmusic.data.remote.UdelpMusicApi
import com.udelpmusic.data.remote.models.AlbumResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ArtistDetailState {
    object Loading : ArtistDetailState()
    data class Success(val albums: List<AlbumResponse>) : ArtistDetailState()
    data class Error(val message: String) : ArtistDetailState()
}

@HiltViewModel
class ArtistDetailViewModel @Inject constructor(
    private val api: UdelpMusicApi,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow<ArtistDetailState>(ArtistDetailState.Loading)
    val state: StateFlow<ArtistDetailState> = _state

    init {
        val artistId = savedStateHandle.get<Long>("artistId")
            ?: savedStateHandle.get<String>("artistId")?.toLongOrNull()
        if (artistId != null) {
            loadAlbums(artistId)
        } else {
            _state.value = ArtistDetailState.Error("Artist ID no proporcionado")
        }
    }

    private fun loadAlbums(artistId: Long) {
        viewModelScope.launch {
            _state.value = ArtistDetailState.Loading
            try {
                val response = api.getArtistAlbums(artistId)
                _state.value = ArtistDetailState.Success(response)
            } catch (e: Exception) {
                _state.value = ArtistDetailState.Error(e.message ?: "Error al cargar álbumes")
            }
        }
    }
}
