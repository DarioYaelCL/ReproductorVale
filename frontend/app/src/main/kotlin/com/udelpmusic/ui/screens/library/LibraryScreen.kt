package com.udelpmusic.ui.screens.library

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.udelpmusic.ui.navigation.Screen
import com.udelpmusic.ui.screens.home.SongItem
import com.udelpmusic.ui.theme.PastelBackground
import com.udelpmusic.ui.theme.PastelPrimary
import com.udelpmusic.ui.theme.PastelTextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    navController: NavController,
    viewModel: LibraryViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val loggedOut by viewModel.loggedOut.collectAsState()

    // Navegar al Auth si se hizo logout
    LaunchedEffect(loggedOut) {
        if (loggedOut) {
            navController.navigate(Screen.Auth.route) {
                popUpTo(0) { inclusive = true }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Mi Biblioteca 📚",
                        fontWeight = FontWeight.Bold,
                        color = PastelPrimary
                    )
                },
                actions = {
                    IconButton(onClick = { viewModel.logout() }) {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = "Cerrar sesión",
                            tint = PastelPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PastelBackground)
            )
        },
        containerColor = PastelBackground
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (state) {
                is LibraryState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = PastelPrimary
                    )
                }
                is LibraryState.Error -> {
                    Text(
                        text = (state as LibraryState.Error).message,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is LibraryState.Success -> {
                    val songs = (state as LibraryState.Success).songs
                    if (songs.isEmpty()) {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("🎵", fontSize = 64.sp)
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                "Tu biblioteca está vacía",
                                style = MaterialTheme.typography.titleMedium,
                                color = PastelTextSecondary
                            )
                            Text(
                                "Guarda canciones con ❤️",
                                style = MaterialTheme.typography.bodyMedium,
                                color = PastelTextSecondary.copy(alpha = 0.7f)
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 16.dp)
                        ) {
                            items(songs, key = { it.id }) { song ->
                                SongItem(song = song) { }
                            }
                        }
                    }
                }
            }
        }
    }
}
