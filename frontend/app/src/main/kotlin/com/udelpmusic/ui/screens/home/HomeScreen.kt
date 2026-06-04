package com.udelpmusic.ui.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.udelpmusic.data.remote.models.SongResponse
import com.udelpmusic.ui.player.PlayerController
import com.udelpmusic.ui.theme.PastelBackground
import com.udelpmusic.ui.theme.PastelPrimary
import com.udelpmusic.ui.theme.PastelTextSecondary

@Composable
fun HomeScreen(
    navController: NavController,
    playerController: PlayerController,
    viewModel: ExploreViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Surface(modifier = Modifier.fillMaxSize(), color = PastelBackground) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "Explorar Canciones 🎵",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PastelPrimary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            when (state) {
                is ExploreState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = PastelPrimary)
                    }
                }
                is ExploreState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = (state as ExploreState.Error).message,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
                is ExploreState.Success -> {
                    val songs = (state as ExploreState.Success).songs
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(songs) { song ->
                            SongItem(song = song) {
                                playerController.play(song)
                                navController.navigate("player/${song.id}")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SongItem(song: SongResponse, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = song.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = song.artistName ?: "Artista Desconocido", fontSize = 14.sp, color = PastelTextSecondary)
        }
    }
}
