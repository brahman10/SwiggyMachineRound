package com.shipsy.shipsymachineround.data.model

sealed class ApiResult<T> {
    data class Success<T>(val data: T) : ApiResult<T>()
    data class Error<T>(val error: Throwable) : ApiResult<T>()
}

suspend fun <T> getResult(suspend : suspend() -> T): ApiResult<T> {
    return try {
         val response = suspend()
         ApiResult.Success(response)
    }catch (e: Exception) {
        ApiResult.Error(e)
    }
}