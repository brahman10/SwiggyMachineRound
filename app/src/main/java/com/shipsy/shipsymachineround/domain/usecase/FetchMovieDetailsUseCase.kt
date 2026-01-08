package com.shipsy.shipsymachineround.domain.usecase

import com.shipsy.shipsymachineround.data.model.MovieDetailsEntity
import com.shipsy.shipsymachineround.domain.repository.MovieDetailsRepository
import javax.inject.Inject

class FetchMovieDetailsUseCase @Inject constructor(
    private val movieDetailsRepository: MovieDetailsRepository
) {
    suspend operator fun invoke(imdbId: String): Result<MovieDetailsEntity> {
        return movieDetailsRepository.getMovieDetails(imdbId)
    }
}

