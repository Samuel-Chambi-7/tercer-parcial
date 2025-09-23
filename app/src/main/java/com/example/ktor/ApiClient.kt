package com.example.ktor

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
object ApiClient{
    val ContactoApi: ContactoApi by lazy {
        Retrofit.Builder()
            .baseUrl("http://47.236.15.28:8000/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ContactoApi::class.java)
    }
}

