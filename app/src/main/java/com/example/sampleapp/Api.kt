package com.example.sampleapp

import retrofit2.http.GET
import retrofit2.http.Path

data class Anime(
    val id: Int = 0,
    val title: String = "",
    val cover: String? = null
)

data class AnimeResponse(
    val data: List<Anime> = emptyList()
)

data class VodResponse(
    val url: String? = null,
    val play_url: String? = null
)

interface ApiService {
    @GET("bangumi/latest?nsfw=false&res=true")
    suspend fun getLatest(): AnimeResponse
}

interface VodApi {
    @GET("vod/{id}/1")
    suspend fun getVod(@Path("id") id: Int): VodResponse
}
