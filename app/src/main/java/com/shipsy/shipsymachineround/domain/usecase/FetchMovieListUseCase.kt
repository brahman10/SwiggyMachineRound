package com.shipsy.shipsymachineround.domain.usecase

import com.shipsy.shipsymachineround.domain.repository.MovieListRepository
import javax.inject.Inject

class FetchMovieListUseCase @Inject constructor(private val movieListRepository: MovieListRepository) {

    suspend operator fun invoke(page:Int, search:String) = movieListRepository.getMovieList(page,search)
}