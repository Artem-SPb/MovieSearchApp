package com.artspb.moviesearchapp

import com.google.gson.annotations.SerializedName
// Я создаю data class для хранения информации об одном фильме.
data class Movie(
    @SerializedName("imdbID") val id: String,
    @SerializedName("Type") val resultType: String,
    @SerializedName("Poster") val image: String,
    @SerializedName("Title") val title: String,
    @SerializedName("Year") val description: String // Год выпуска запишем в поле description
)

