package com.waltiq.postssimpletask.di

import com.waltiq.postssimpletask.data.remote.api.ApiService
import com.waltiq.postssimpletask.data.remote.client.OkHttpClientProvider
import com.waltiq.postssimpletask.data.remote.client.RetrofitClient
import com.waltiq.postssimpletask.data.remote.interceptors.LoggingInterceptor
import com.waltiq.postssimpletask.data.remote.repository.AppRepository
import com.waltiq.postssimpletask.data.remote.repository.AppRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideHttpLoggingInterceptor(): HttpLoggingInterceptor {
        return LoggingInterceptor.create()
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
    ): OkHttpClient {
        return OkHttpClientProvider.create(
            loggingInterceptor,
        )
    }

    @Provides
    @Singleton
    fun provideRetrofitClient(
        okHttpClient: OkHttpClient
    ): Retrofit {
        return RetrofitClient.createRetrofit(okHttpClient)
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideAppRepository(apiService: ApiService): AppRepository {
        return AppRepositoryImpl(apiService)
    }
}