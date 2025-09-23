package com.example.ktor

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.*
interface ContactoApi {
    @GET("unicorns")
    suspend fun getContacto(): List<Contacto>

    @POST("unicorns")
    suspend fun addContacto(@Body pet: Contacto): Contacto

    @PUT("unicorns/{id}")
    suspend fun updateContacto(@Path("id") id: Int, @Body pet: Contacto): Contacto

    @DELETE("unicorns/{id}")
    suspend fun deletePet(@Path("id") id: Int)
}

