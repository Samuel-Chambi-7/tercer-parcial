package com.example.ktor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PetApp(viewModel: PetViewModel) {
    val pets by viewModel.pets.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadPets()
    }

    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var colour by remember { mutableStateOf("") }
    var editingId by remember { mutableStateOf<String?>(null) }

    Column(Modifier.padding(16.dp)) {
        Text("Lista de Mascotas", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(8.dp))

        LazyColumn {
            items(pets) { pet ->
                Card(
                    Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                ) {
                    Column(Modifier.padding(8.dp)) {
                        Text("Nombre: ${pet.name}")
                        Text("Edad: ${pet.age}")
                        Text("Color: ${pet.colour}")
                        Row {
                            Button(onClick = {
                                // Eliminar
                                viewModel.deletePet(pet._id!!)
                            }, modifier = Modifier.padding(end = 8.dp)) {
                                Text("Eliminar")
                            }
                            Button(onClick = {
                                // Editar -> cargamos en los TextField
                                editingId = pet._id
                                name = pet.name
                                age = pet.age.toString()
                                colour = pet.colour
                            }) {
                                Text("Editar")
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Edad") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        OutlinedTextField(
            value = colour,
            onValueChange = { colour = it },
            label = { Text("Color") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                if (name.isNotBlank() && age.isNotBlank() && colour.isNotBlank()) {
                    val pet = Pet(
                        _id = editingId, // null = nuevo, !=null = editar
                        name = name,
                        age = age.toInt(),
                        colour = colour
                    )
                    if (editingId == null) {
                        viewModel.addPet(pet)
                    } else {
                        viewModel.updatePet(pet)
                    }
                    // limpiar
                    name = ""
                    age = ""
                    colour = ""
                    editingId = null
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (editingId == null) "Agregar Mascota" else "Actualizar Mascota")
        }
    }
}


