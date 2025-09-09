package com.example.ktor

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    val petApi: PetApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://crudcrud.com/api/858c320857cf4ce08bae94b2e747eaed/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PetApi::class.java)
    }
}
