package com.example.ktor

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.*
interface ContactoApi {
    @GET("contactos")
    suspend fun getContacto(): List<Contacto>

    @POST("contactos")
    suspend fun addContacto(@Body contacto: Contacto): Contacto

    @PUT("contactos/{id}")
    suspend fun updateContacto(@Path("id") id: Int, @Body contacto: Contacto): Contacto

    @DELETE("contactos/{id}")
    suspend fun deleteContacto(@Path("id") id: Int)
}

