package com.example.ktor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ContactoApp(viewModel: ContactoViewModel) {
    val contactos by viewModel.contactos.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadContacto()
    }

    var nombre by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var editingId by remember { mutableStateOf<String?>(null) }

    Column(Modifier.padding(16.dp)) {
        Text("Lista de Contactos", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(8.dp))

        LazyColumn {
            items(contactos) { contacto ->
                Card(
                    Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                ) {
                    Column(Modifier.padding(8.dp)) {
                        Text("Nombre: ${contacto.nombre}")
                        Text("Telefono: ${contacto.telefono}")
                        Text("Correo: ${contacto.correo}")
                        Text("Direccion: ${contacto.direccion}")
                        Row {
                            Button(onClick = {
                                // Eliminar
                                viewModel.deleteContacto(contacto.id!!)
                            }, modifier = Modifier.padding(end = 8.dp)) {
                                Text("Eliminar")
                            }
                            Button(onClick = {
                                // Editar -> cargamos en los TextField
                                editingId = contacto.id
                                nombre = contacto.nombre
                                telefono = contacto.telefono
                                correo = contacto.correo
                                direccion = contacto.direccion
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
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        OutlinedTextField(
            value = telefono,
            onValueChange = { telefono = it },
            label = { Text("Telefono") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        OutlinedTextField(
            value = direccion,
            onValueChange = { direccion = it },
            label = { Text("Direccion") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                if (nombre.isNotBlank() && telefono.isNotBlank() && correo.isNotBlank() && direccion.isNotBlank()) {
                    val contacto = Contacto(
                        id = editingId,
                        nombre = nombre,
                        telefono = telefono,
                        correo = correo,
                        direccion = direccion
                    )
                    if (editingId == null) {
                        viewModel.addContacto(contacto)
                    } else {
                        viewModel.updateContacto(contacto)
                    }
                    // limpiar
                    nombre = ""
                    telefono = ""
                    correo = ""
                    direccion = ""
                    editingId = null
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (editingId == null) "Agregar Contacto" else "Actualizar Contacto")
        }
    }
}


