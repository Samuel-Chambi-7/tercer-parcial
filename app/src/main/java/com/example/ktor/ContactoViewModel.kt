package com.example.ktor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ContactoViewModel : ViewModel() {
    private val _contactos = MutableStateFlow<List<Contacto>>(emptyList())
    val contactos = _contactos.asStateFlow()

    fun loadContacto() {
        viewModelScope.launch {
            try {
                _contactos.value = ApiClient.ContactoApi.getContacto()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun addContacto(contacto: Contacto) {
        viewModelScope.launch {
            try {
                ApiClient.ContactoApi.addContacto(contacto)
                loadContacto()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun updateContacto(contacto: Contacto) {
        viewModelScope.launch {
            try {
                contacto.id?.let { ApiClient.ContactoApi.updateContacto(it, contacto) }
                loadContacto()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun deleteContacto(id: Int) {
        viewModelScope.launch {
            try {
                ApiClient.ContactoApi.deletePet(id)
                loadContacto()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}