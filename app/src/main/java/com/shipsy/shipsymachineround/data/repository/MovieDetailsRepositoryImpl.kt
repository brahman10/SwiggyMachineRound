package com.shipsy.shipsymachineround.data.repository

import com.shipsy.shipsymachineround.data.api.ApiClient
import com.shipsy.shipsymachineround.data.model.ApiResult
import com.shipsy.shipsymachineround.data.model.MovieDetailsEntity
import com.shipsy.shipsymachineround.data.model.getResult
import com.shipsy.shipsymachineround.domain.repository.MovieDetailsRepository
import javax.inject.Inject

class MovieDetailsRepositoryImpl @Inject constructor(
    private val apiClient: ApiClient,
    private val apiKey: String
) : MovieDetailsRepository {
    
    override suspend fun getMovieDetails(imdbId: String): Result<MovieDetailsEntity> {
        return when (val result = getResult { apiClient.getMovieDetails(apiKey, imdbId) }) {
            is ApiResult.Success -> {
                result.data?.let {
                    if (it.response == "True") {
                        Result.success(it)
                    } else {
                        Result.failure(Exception("Movie not found"))
                    }
                } ?: Result.failure(Exception("No data received"))
            }
            is ApiResult.Error -> {
                Result.failure(result.error)
            }
        }
    }
}

