package com.udelpmusic.ui.screens.album

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.udelpmusic.ui.screens.home.SongItem
import com.udelpmusic.ui.theme.PastelBackground
import com.udelpmusic.ui.theme.PastelPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlbumDetailScreen(
    albumTitle: String,
    navController: NavController,
    viewModel: AlbumDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(albumTitle) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PastelBackground,
                    titleContentColor = PastelPrimary,
                    navigationIconContentColor = PastelPrimary
                )
            )
        },
        containerColor = PastelBackground
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (state) {
                is AlbumDetailState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = PastelPrimary)
                }
                is AlbumDetailState.Error -> {
                    Text(
                        text = (state as AlbumDetailState.Error).message,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is AlbumDetailState.Success -> {
                    val songs = (state as AlbumDetailState.Success).songs
                    if (songs.isEmpty()) {
                        Text("No hay canciones en este álbum.", modifier = Modifier.align(Alignment.Center))
                    } else {
                        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                            items(songs) { song ->
                                SongItem(song = song) {
                                    // TODO: Navigate to player or start playback
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
