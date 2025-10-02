package com.waltiq.postssimpletask.data.remote.interceptors

import okhttp3.logging.HttpLoggingInterceptor

class LoggingInterceptor {

    companion object {
        fun create(): HttpLoggingInterceptor {
            val loggingInterceptor = HttpLoggingInterceptor { message ->
                println("HTTP_LOG: $message")
            }

            loggingInterceptor.level = if (true) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
            return loggingInterceptor
        }
    }
}