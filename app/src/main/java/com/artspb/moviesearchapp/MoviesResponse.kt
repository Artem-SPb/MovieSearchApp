package com.artspb.moviesearchapp

import com.google.gson.annotations.SerializedName

class MoviesResponse(
    // В OMDb API массив с фильмами называется "Search", а не "results"
    @SerializedName("Search") val results: List<Movie>?,
    @SerializedName("Response") val response: String, // OMDb возвращает "True" или "False"
    @SerializedName("Error") val errorMessage: String?
)
