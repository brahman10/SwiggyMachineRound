package com.shipsy.shipsymachineround.data.api

import com.shipsy.shipsymachineround.data.model.MovieDetailsEntity
import com.shipsy.shipsymachineround.data.model.MovieListResponseEntity
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiClient {

    @GET(".")
    suspend fun getMovieList(@Query("apikey") apiKey: String, @Query("page") page: Int, @Query("s") searchQuery: String): MovieListResponseEntity?
    
    @GET(".")
    suspend fun getMovieDetails(@Query("apikey") apiKey: String, @Query("i") imdbId: String): MovieDetailsEntity?
}