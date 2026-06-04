package com.udelpmusic.data.remote.models

data class SongResponse(
    val id: Long,
    val title: String,
    val durationSeconds: Int,
    val trackNumber: Int?,
    val filePath: String,
    val genre: String?,
    val albumId: Long?,
    val albumTitle: String?,
    val artistId: Long?,
    val artistName: String?
)

data class ArtistResponse(
    val id: Long,
    val name: String,
    val bio: String?,
    val imageUrl: String?
)

data class AlbumResponse(
    val id: Long,
    val title: String,
    val coverUrl: String?,
    val releaseYear: Int?,
    val genre: String?,
    val artistId: Long,
    val artistName: String
)

data class GlobalSearchResponse(
    val artists: List<ArtistResponse>,
    val albums: List<AlbumResponse>,
    val songs: List<SongResponse>
)
