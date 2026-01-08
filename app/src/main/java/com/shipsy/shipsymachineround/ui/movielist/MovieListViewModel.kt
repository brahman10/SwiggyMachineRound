package com.shipsy.shipsymachineround.ui.movielist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.shipsy.shipsymachineround.data.model.MovieListItemEntity
import com.shipsy.shipsymachineround.domain.usecase.FetchMovieListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject

@HiltViewModel
class MovieListViewModel @Inject constructor(private val movieListUseCase: FetchMovieListUseCase) :
    ViewModel() {
    
    private val searchQuery = MutableStateFlow("titanic")
    
    val movieList: Flow<PagingData<MovieListItemEntity>> = searchQuery
        .flatMapLatest { query ->
            if (query.isBlank()) {
                kotlinx.coroutines.flow.flowOf(PagingData.empty())
            } else {
                movieListUseCase.invoke(1, query)
            }
        }
        .cachedIn(viewModelScope)

    fun searchMovies(query: String) {
        searchQuery.value = query.trim()
    }
}