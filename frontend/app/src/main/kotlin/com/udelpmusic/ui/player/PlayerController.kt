package com.udelpmusic.ui.player

import android.content.ComponentName
import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.ListenableFuture
import com.google.common.util.concurrent.MoreExecutors
import com.udelpmusic.BuildConfig
import com.udelpmusic.data.remote.models.SongResponse
import com.udelpmusic.player.MusicService
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Singleton que mantiene el estado global del reproductor y controla el MediaController.
 * Compartido entre Miniplayer, Fullplayer y los SongItems.
 */
@Singleton
class PlayerController @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var mediaController: MediaController? = null
    private var controllerFuture: ListenableFuture<MediaController>? = null

    private val _currentSong = MutableStateFlow<SongResponse?>(null)
    val currentSong: StateFlow<SongResponse?> = _currentSong

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying

    private val _progress = MutableStateFlow(0f)
    val progress: StateFlow<Float> = _progress

    private var progressJob: Job? = null

    fun setup() {
        if (mediaController != null) return

        val sessionToken = SessionToken(context, ComponentName(context, MusicService::class.java))
        controllerFuture = MediaController.Builder(context, sessionToken).buildAsync()
        controllerFuture?.addListener({
            mediaController = controllerFuture?.get()
            mediaController?.addListener(object : Player.Listener {
                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    _isPlaying.value = isPlaying
                    if (isPlaying) startProgressUpdate() else stopProgressUpdate()
                }

                override fun onPlaybackStateChanged(playbackState: Int) {
                    if (playbackState == Player.STATE_ENDED) {
                        _isPlaying.value = false
                        stopProgressUpdate()
                    }
                }
            })
        }, MoreExecutors.directExecutor())
    }

    fun play(song: SongResponse) {
        _currentSong.value = song
        _progress.value = 0f
        
        val streamUrl = "${BuildConfig.API_BASE_URL}stream/${song.id}"
        val mediaItem = MediaItem.fromUri(streamUrl)
        
        mediaController?.let { controller ->
            controller.setMediaItem(mediaItem)
            controller.prepare()
            controller.play()
        }
    }

    fun togglePlayPause() {
        mediaController?.let { controller ->
            if (controller.isPlaying) {
                controller.pause()
            } else {
                controller.play()
            }
        }
    }

    fun updateProgress(value: Float) {
        _progress.value = value
        mediaController?.let { controller ->
            val duration = controller.duration
            if (duration > 0) {
                controller.seekTo((value * duration).toLong())
            }
        }
    }

    private fun startProgressUpdate() {
        progressJob?.cancel()
        progressJob = CoroutineScope(Dispatchers.Main).launch {
            while (isActive) {
                mediaController?.let { controller ->
                    if (controller.duration > 0) {
                        _progress.value = controller.currentPosition.toFloat() / controller.duration
                    }
                }
                delay(1000)
            }
        }
    }

    private fun stopProgressUpdate() {
        progressJob?.cancel()
    }

    fun clear() {
        _currentSong.value = null
        _isPlaying.value = false
        _progress.value = 0f
        mediaController?.stop()
        stopProgressUpdate()
    }
}
