package com.example.actividadlistas

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.actividadlistas.model.Producto

class RegistroActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PantallaRegistro()
        }
    }
}

val tiposProducto = listOf("Tecnología", "Ropa", "Alimentos", "Hogar")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro() {
    val context = LocalContext.current

    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var tipoSeleccionado by remember { mutableStateOf("") }
    var menuExpandido by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registrar Producto") },
                navigationIcon = {
                    TextButton(onClick = { (context as Activity).finish() }) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .padding(paddingInterno)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            TextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del producto") },
                modifier = Modifier.fillMaxWidth()
            )

            TextField(
                value = precio,
                onValueChange = { input ->
                    val soloNumeros = input.replace(",", "").filter { it.isDigit() }
                    precio = if (soloNumeros.isNotEmpty()) {
                        val numero = soloNumeros.toLong()
                        "%,d".format(numero)
                    } else {
                        ""
                    }
                },
                label = { Text("Precio") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = menuExpandido,
                onExpandedChange = { menuExpandido = !menuExpandido }
            ) {
                TextField(
                    value = tipoSeleccionado,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tipo de producto") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuExpandido)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = menuExpandido,
                    onDismissRequest = { menuExpandido = false }
                ) {
                    tiposProducto.forEach { tipo ->
                        DropdownMenuItem(
                            text = { Text(tipo) },
                            onClick = {
                                tipoSeleccionado = tipo
                                menuExpandido = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    if (nombre.isNotBlank() && precio.isNotBlank() && tipoSeleccionado.isNotBlank()) {
                        listaProductos.add(Producto(nombre, precio, tipoSeleccionado))
                        nombre = ""
                        precio = ""
                        tipoSeleccionado = ""
                        mensaje = "✅ Producto registrado correctamente"
                    } else {
                        mensaje = "⚠️ Completa todos los campos"
                    }
                }
            ) {
                Text("Registrar")
            }

            if (mensaje.isNotBlank()) {
                Text(text = mensaje, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}