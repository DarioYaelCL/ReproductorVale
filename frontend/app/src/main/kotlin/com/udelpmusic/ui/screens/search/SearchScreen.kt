package com.udelpmusic.ui.screens.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.udelpmusic.ui.screens.home.SearchState
import com.udelpmusic.ui.screens.home.ExploreViewModel
import com.udelpmusic.ui.screens.home.SongItem
import com.udelpmusic.ui.player.PlayerController
import com.udelpmusic.ui.theme.PastelBackground
import com.udelpmusic.ui.theme.PastelPrimary

@Composable
fun SearchScreen(
    navController: NavController,
    playerController: PlayerController,
    viewModel: ExploreViewModel = hiltViewModel()
) {
    val searchState by viewModel.searchResults.collectAsState()
    var query by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = PastelBackground) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = { 
                    query = it
                    viewModel.search(it)
                },
                label = { Text("Buscar canciones o artistas...") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PastelPrimary,
                    unfocusedBorderColor = PastelPrimary.copy(alpha = 0.5f),
                    focusedLabelColor = PastelPrimary,
                    cursorColor = PastelPrimary
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            when (searchState) {
                is SearchState.Loading -> {
                    if (query.isNotBlank()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = PastelPrimary)
                        }
                    }
                }
                is SearchState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = (searchState as SearchState.Error).message,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
                is SearchState.Success -> {
                    val results = (searchState as SearchState.Success).results
                    if (results.artists.isEmpty() && results.albums.isEmpty() && results.songs.isEmpty() && query.isNotBlank()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("No se encontraron resultados 😔")
                        }
                    } else {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            if (results.artists.isNotEmpty()) {
                                item { Text("Artistas", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(vertical = 8.dp)) }
                                items(results.artists) { artist ->
                                    Card(
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable {
                                            navController.navigate("artistDetail/${artist.id}/${artist.name}")
                                        },
                                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                                    ) {
                                        Text(text = artist.name, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.bodyLarge)
                                    }
                                }
                            }
                            if (results.albums.isNotEmpty()) {
                                item { Text("Álbumes", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(vertical = 8.dp)) }
                                items(results.albums) { album ->
                                    Card(
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable {
                                            navController.navigate("albumDetail/${album.id}/${album.title}")
                                        },
                                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                                    ) {
                                        Text(text = album.title + " - " + album.artistName, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.bodyLarge)
                                    }
                                }
                            }
                            if (results.songs.isNotEmpty()) {
                                item { Text("Canciones", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(vertical = 8.dp)) }
                                items(results.songs) { song ->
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
    }
}
