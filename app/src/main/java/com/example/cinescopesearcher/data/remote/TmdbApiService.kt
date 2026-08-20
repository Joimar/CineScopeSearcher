package com.example.cinescopesearcher.data.remote

import com.example.cinescopesearcher.data.remote.dto.MovieResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface TmdbApiService {

    @GET("movie/popular")
    suspend fun getPopularMovies(
    @Query("api_key") apiKey: String = "SUA_API_KEY_AQUI",
    @Query("language") language: String = "pt-BR",
    @Query("page") page: Int = 1
    ): MovieResponseDto // Me Certificar de criar o DTO/Response da API
}