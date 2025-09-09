package com.example.ktor


import retrofit2.Response


import retrofit2.http.*

interface PetApi {
    @GET("unicorns")
    suspend fun getPets(): List<Pet>

    @POST("unicorns")
    suspend fun addPet(@Body pet: Pet): Pet

    @PUT("unicorns/{id}")
    suspend fun updatePet(@Path("id") id: String, @Body pet: Pet): Pet

    @DELETE("unicorns/{id}")
    suspend fun deletePet(@Path("id") id: String)
}


