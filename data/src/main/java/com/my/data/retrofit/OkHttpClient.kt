package com.my.data.retrofit

import okhttp3.logging.HttpLoggingInterceptor

class OkHttpClient {

    private val interceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    val okHttpClient: okhttp3.OkHttpClient by lazy {
        okhttp3.OkHttpClient.Builder().addInterceptor(interceptor).build()
    }
}