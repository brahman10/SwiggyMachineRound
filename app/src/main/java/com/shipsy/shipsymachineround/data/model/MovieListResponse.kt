package com.shipsy.shipsymachineround.data.model

import com.google.gson.annotations.SerializedName

data class MovieListResponseEntity(
    @SerializedName("Search") val movies: List<MovieListItemEntity>?,
    @SerializedName("totalResults") val totalResults: String?,
    @SerializedName("Response") val response: String?
)
data class MovieListItemEntity(
    @SerializedName("Title") val title: String,
    @SerializedName("Year") val year: String,
    @SerializedName("imdbID") val imdbId: String,
    @SerializedName("Type") val type: String,
    @SerializedName("Poster") val poster: String
)
