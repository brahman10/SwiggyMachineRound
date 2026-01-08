package com.shipsy.shipsymachineround.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.shipsy.shipsymachineround.data.MovieListPagingSource
import com.shipsy.shipsymachineround.data.api.ApiClient
import com.shipsy.shipsymachineround.data.model.MovieListItemEntity
import com.shipsy.shipsymachineround.domain.repository.MovieListRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieListRepositoryImpl @Inject constructor(
    private val apiService: ApiClient,
    private val apiKey: String
) : MovieListRepository {

    override suspend fun getMovieList(page: Int, searchQuery: String): Flow<PagingData<MovieListItemEntity>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { MovieListPagingSource(apiService, searchQuery, apiKey) }
        ).flow
    }
}