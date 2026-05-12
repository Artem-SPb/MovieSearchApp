package com.artspb.moviesearchapp

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface IMDbApi {
    @GET("/")
    fun findMovie(
        @Query("apikey") apiKey: String,
        @Query("s") expression: String
    ): Call<MoviesResponse>
}

