package com.udelpmusic.data.remote

import com.udelpmusic.data.remote.models.*
import retrofit2.http.Body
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
    suspend fun getSongs(): List<Any>

    @GET("songs/{id}")
    suspend fun getSong(@Path("id") id: Long): Any

    @GET("songs/search")
    suspend fun searchSongs(@Query("q") query: String): List<Any>
    
    @GET("songs/recent")
    suspend fun getRecentSongs(): List<Any>
}
