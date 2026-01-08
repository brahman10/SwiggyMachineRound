package com.shipsy.shipsymachineround.di

import com.shipsy.shipsymachineround.data.api.ApiClient
import com.shipsy.shipsymachineround.data.repository.MovieDetailsRepositoryImpl
import com.shipsy.shipsymachineround.data.repository.MovieListRepositoryImpl
import com.shipsy.shipsymachineround.domain.repository.MovieDetailsRepository
import com.shipsy.shipsymachineround.domain.repository.MovieListRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Singleton
    @Provides
    fun provideBaseURL(): String {
        return "https://www.omdbapi.com/"
    }

    @Singleton
    @Provides
    fun provideOkhttpClient(): OkHttpClient {
        return OkHttpClient.Builder().build()
    }

    @Singleton
    @Provides
    fun provideRetrofit(okhttpClient: OkHttpClient, baseURL: String): Retrofit {
        return Retrofit.Builder().baseUrl(baseURL).addConverterFactory(GsonConverterFactory.create()).client(okhttpClient).build()
    }

    @Singleton
    @Provides
    fun provideApiService(retrofit: Retrofit): ApiClient {
        return retrofit.create(ApiClient::class.java)
    }

    @Singleton
    @Provides
    fun provideMovieRepository(apiClient: ApiClient): MovieListRepository =
        MovieListRepositoryImpl(apiClient, "e72c6ba7")
    
    @Singleton
    @Provides
    fun provideMovieDetailsRepository(apiClient: ApiClient): MovieDetailsRepository =
        MovieDetailsRepositoryImpl(apiClient, "e72c6ba7")
}