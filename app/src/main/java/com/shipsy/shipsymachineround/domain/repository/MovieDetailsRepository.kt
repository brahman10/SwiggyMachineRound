package com.shipsy.shipsymachineround.domain.repository

import com.shipsy.shipsymachineround.data.model.MovieDetailsEntity

interface MovieDetailsRepository {
    suspend fun getMovieDetails(imdbId: String): Result<MovieDetailsEntity>
}

