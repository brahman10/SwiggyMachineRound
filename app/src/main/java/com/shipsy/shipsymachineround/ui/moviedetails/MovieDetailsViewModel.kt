package com.shipsy.shipsymachineround.ui.moviedetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shipsy.shipsymachineround.data.model.MovieDetailsEntity
import com.shipsy.shipsymachineround.domain.usecase.FetchMovieDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailsViewModel @Inject constructor(
    private val fetchMovieDetailsUseCase: FetchMovieDetailsUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<MovieDetailsUiState>(MovieDetailsUiState.Loading)
    val uiState: StateFlow<MovieDetailsUiState> = _uiState.asStateFlow()
    
    fun loadMovieDetails(imdbId: String) {
        viewModelScope.launch {
            _uiState.value = MovieDetailsUiState.Loading
            fetchMovieDetailsUseCase(imdbId)
                .onSuccess { movieDetails ->
                    _uiState.value = MovieDetailsUiState.Success(movieDetails)
                }
                .onFailure { error ->
                    _uiState.value = MovieDetailsUiState.Error(error.message ?: "Unknown error")
                }
        }
    }
}

sealed class MovieDetailsUiState {
    data object Loading : MovieDetailsUiState()
    data class Success(val movieDetails: MovieDetailsEntity) : MovieDetailsUiState()
    data class Error(val message: String) : MovieDetailsUiState()
}

