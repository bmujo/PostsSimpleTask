package com.waltiq.postssimpletask.data.remote.client

import com.waltiq.postssimpletask.utils.NetworkConstants
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

class OkHttpClientProvider private constructor() {

    companion object {
        fun create(
            loggingInterceptor: Interceptor,
        ): OkHttpClient {
            return OkHttpClient.Builder()
                .connectTimeout(NetworkConstants.CONNECT_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .readTimeout(NetworkConstants.READ_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .writeTimeout(NetworkConstants.WRITE_TIMEOUT_SECONDS, TimeUnit.SECONDS)

                .addInterceptor(loggingInterceptor)

                .retryOnConnectionFailure(true)
                .cache(null)
                .build()
        }
    }
}