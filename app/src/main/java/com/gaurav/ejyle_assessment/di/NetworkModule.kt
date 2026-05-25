package com.gaurav.ejyle_assessment.di

import com.gaurav.ejyle_assessment.data.remote.CustomerApiService
import com.gaurav.ejyle_assessment.data.repository.CustomerRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class NetworkModule {

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val customerApiService: CustomerApiService =
        retrofit.create(CustomerApiService::class.java)

    val customerRepository: CustomerRepository =
        CustomerRepository(customerApiService)

    companion object {
        private const val BASE_URL = "https://6a13f2b16c7db8aac053925b.mockapi.io/api/v1/"
    }
}
