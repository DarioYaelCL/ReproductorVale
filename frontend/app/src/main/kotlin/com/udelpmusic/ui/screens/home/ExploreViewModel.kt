package com.udelpmusic.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.udelpmusic.data.remote.UdelpMusicApi
import com.udelpmusic.data.remote.models.SongResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ExploreState {
    object Loading : ExploreState()
    data class Success(val songs: List<SongResponse>) : ExploreState()
    data class Error(val message: String) : ExploreState()
}

sealed class SearchState {
    object Loading : SearchState()
    data class Success(val results: com.udelpmusic.data.remote.models.GlobalSearchResponse) : SearchState()
    data class Error(val message: String) : SearchState()
}

@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val api: UdelpMusicApi
) : ViewModel() {

    private val _state = MutableStateFlow<ExploreState>(ExploreState.Loading)
    val state: StateFlow<ExploreState> = _state

    private val _searchResults = MutableStateFlow<SearchState>(SearchState.Loading)
    val searchResults: StateFlow<SearchState> = _searchResults

    init {
        loadSongs()
    }

    fun loadSongs() {
        viewModelScope.launch {
            _state.value = ExploreState.Loading
            try {
                val response = api.getSongs()
                _state.value = ExploreState.Success(response)
            } catch (e: Exception) {
                _state.value = ExploreState.Error(e.message ?: "Error al cargar canciones")
            }
        }
    }

    fun search(query: String) {
        if (query.isBlank()) {
            _searchResults.value = SearchState.Success(
                com.udelpmusic.data.remote.models.GlobalSearchResponse(emptyList(), emptyList(), emptyList())
            )
            return
        }
        viewModelScope.launch {
            _searchResults.value = SearchState.Loading
            try {
                val response = api.globalSearch(query)
                _searchResults.value = SearchState.Success(response)
            } catch (e: Exception) {
                _searchResults.value = SearchState.Error(e.message ?: "Error en la búsqueda")
            }
        }
    }
}
