package com.example.ktor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PetViewModel : ViewModel() {
    private val _pets = MutableStateFlow<List<Pet>>(emptyList())
    val pets = _pets.asStateFlow()

    fun loadPets() {
        viewModelScope.launch {
            try {
                _pets.value = ApiClient.petApi.getPets()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun addPet(pet: Pet) {
        viewModelScope.launch {
            try {
                ApiClient.petApi.addPet(pet)
                loadPets()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun updatePet(pet: Pet) {
        viewModelScope.launch {
            try {
                pet._id?.let { ApiClient.petApi.updatePet(it, pet) }
                loadPets()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun deletePet(id: String) {
        viewModelScope.launch {
            try {
                ApiClient.petApi.deletePet(id)
                loadPets()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
