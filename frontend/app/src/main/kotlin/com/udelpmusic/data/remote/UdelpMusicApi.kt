package com.udelpmusic.data.remote

import com.udelpmusic.data.remote.models.*
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface UdelpMusicApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @GET("songs")
    suspend fun getSongs(): List<SongResponse>

    @GET("songs/{id}")
    suspend fun getSong(@Path("id") id: Long): SongResponse

    @GET("songs/search")
    suspend fun searchSongs(@Query("q") query: String): List<SongResponse>
    
    @GET("songs/recent")
    suspend fun getRecentSongs(): List<SongResponse>

    @GET("search")
    suspend fun globalSearch(@Query("q") query: String): GlobalSearchResponse

    @GET("artists/{id}")
    suspend fun getArtist(@Path("id") id: Long): ArtistResponse

    @GET("artists/{id}/albums")
    suspend fun getArtistAlbums(@Path("id") id: Long): List<AlbumResponse>

    @GET("albums/{id}/songs")
    suspend fun getAlbumSongs(@Path("id") id: Long): List<SongResponse>

    @GET("library/user/{userId}")
    suspend fun getSavedSongs(@Path("userId") userId: Long): List<SongResponse>

    @POST("library/user/{userId}/songs/{songId}")
    suspend fun addToLibrary(@Path("userId") userId: Long, @Path("songId") songId: Long)

    @DELETE("library/user/{userId}/songs/{songId}")
    suspend fun removeFromLibrary(@Path("userId") userId: Long, @Path("songId") songId: Long)

    @GET("library/user/{userId}/songs/{songId}/saved")
    suspend fun isSaved(@Path("userId") userId: Long, @Path("songId") songId: Long): Boolean
}
