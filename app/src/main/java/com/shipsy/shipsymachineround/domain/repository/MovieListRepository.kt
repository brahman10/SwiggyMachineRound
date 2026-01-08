package com.shipsy.shipsymachineround.domain.repository

import androidx.paging.PagingData
import com.shipsy.shipsymachineround.data.model.ApiResult
import com.shipsy.shipsymachineround.data.model.MovieListItemEntity
import com.shipsy.shipsymachineround.data.model.MovieListResponseEntity
import kotlinx.coroutines.flow.Flow

interface MovieListRepository {
    suspend fun getMovieList(page: Int, searchQuery: String) : Flow<PagingData<MovieListItemEntity>>
}