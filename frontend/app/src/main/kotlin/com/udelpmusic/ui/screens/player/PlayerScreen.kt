package com.udelpmusic.ui.screens.player

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.udelpmusic.ui.theme.PastelBackground
import com.udelpmusic.ui.theme.PastelPrimary
import com.udelpmusic.ui.theme.PastelSurface
import com.udelpmusic.ui.theme.PastelTextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerScreen(
    navController: NavController,
    songId: Long,
    viewModel: PlayerViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val isPlaying by viewModel.playerController.isPlaying.collectAsState()
    val progress by viewModel.playerController.progress.collectAsState()
    val isSaved by viewModel.isSaved.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = PastelPrimary
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.toggleSaved() }) {
                        Icon(
                            imageVector = if (isSaved) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = if (isSaved) "Quitar de biblioteca" else "Agregar a biblioteca",
                            tint = if (isSaved) PastelPrimary else PastelTextSecondary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PastelBackground)
            )
        },
        containerColor = PastelBackground
    ) { padding ->
        when (state) {
            is PlayerState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = PastelPrimary)
                }
            }
            is PlayerState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = (state as PlayerState.Error).message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
            is PlayerState.Success -> {
                val song = (state as PlayerState.Success).song
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(horizontal = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly
                ) {
                    // Portada de álbum simulada
                    Box(
                        modifier = Modifier
                            .size(280.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(PastelPrimary.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🎵", fontSize = 100.sp)
                    }

                    // Info de canción
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = song.title,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = PastelPrimary,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = song.artistName ?: "Artista desconocido",
                            fontSize = 16.sp,
                            color = PastelTextSecondary,
                            textAlign = TextAlign.Center
                        )
                        if (song.albumTitle != null) {
                            Text(
                                text = song.albumTitle,
                                fontSize = 14.sp,
                                color = PastelTextSecondary.copy(alpha = 0.7f)
                            )
                        }
                    }

                    // Barra de progreso
                    Column {
                        Slider(
                            value = progress,
                            onValueChange = { viewModel.playerController.updateProgress(it) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = SliderDefaults.colors(
                                thumbColor = PastelPrimary,
                                activeTrackColor = PastelPrimary,
                                inactiveTrackColor = PastelPrimary.copy(alpha = 0.3f)
                            )
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("0:00", fontSize = 12.sp, color = PastelTextSecondary)
                            val dur = song.durationSeconds
                            Text("${dur / 60}:${"%02d".format(dur % 60)}", fontSize = 12.sp, color = PastelTextSecondary)
                        }
                    }

                    // Controles
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { /* Anterior */ }) {
                            Icon(
                                Icons.Default.SkipPrevious,
                                contentDescription = "Anterior",
                                tint = PastelPrimary,
                                modifier = Modifier.size(40.dp)
                            )
                        }

                        // Botón play/pause grande
                        FilledIconButton(
                            onClick = { viewModel.playerController.togglePlayPause() },
                            modifier = Modifier.size(72.dp),
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = PastelPrimary
                            ),
                            shape = CircleShape
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = if (isPlaying) "Pausar" else "Reproducir",
                                tint = PastelSurface,
                                modifier = Modifier.size(36.dp)
                            )
                        }

                        IconButton(onClick = { /* Siguiente */ }) {
                            Icon(
                                Icons.Default.SkipNext,
                                contentDescription = "Siguiente",
                                tint = PastelPrimary,
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
