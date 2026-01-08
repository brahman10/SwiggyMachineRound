package com.shipsy.shipsymachineround.data

import androidx.paging.PagingSource
import androidx.paging.PagingSource.LoadResult.*
import androidx.paging.PagingState
import com.shipsy.shipsymachineround.data.api.ApiClient
import com.shipsy.shipsymachineround.data.model.ApiResult
import com.shipsy.shipsymachineround.data.model.MovieListItemEntity
import com.shipsy.shipsymachineround.data.model.getResult
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject

class MovieListPagingSource @Inject constructor(
    private val apiClient: ApiClient,
    private val searchQuery: String,
    private val apiKey: String
) : PagingSource<Int, MovieListItemEntity>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, MovieListItemEntity> {
        return try {
            val currentPage = params.key ?: 1
            val response = getResult { apiClient.getMovieList(apiKey, currentPage, searchQuery) }
            println("response $response")
            when (response) {
                is ApiResult.Success -> {
                    val movieList = response.data?.movies
                    val nextPage =
                        if (movieList.isNullOrEmpty()) null else currentPage+1
                    Page(
                        data = movieList ?: emptyList(),
                        prevKey = if (currentPage == 1) null else currentPage - 1,
                        nextKey = nextPage
                    )
                }

                is ApiResult.Error<*> -> {
                    LoadResult.Error(response.error)
                }
            }
        } catch (exception: IOException) {
            LoadResult.Error(exception)
        } catch (e: HttpException) {
            LoadResult.Error(e)
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, MovieListItemEntity>): Int? {
        return state.anchorPosition
    }

}