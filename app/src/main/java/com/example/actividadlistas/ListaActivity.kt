package com.example.actividadlistas

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.actividadlistas.model.Producto

class ListaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PantallaLista()
        }
    }
}

fun iconoPorTipo(tipo: String): String {
    return when (tipo) {
        "Tecnología" -> "💻"
        "Ropa"       -> "👕"
        "Alimentos"  -> "🍎"
        "Hogar"      -> "🏠"
        else         -> "📦"
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista() {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de Productos") },
                navigationIcon = {
                    TextButton(onClick = { (context as Activity).finish() }) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { paddingInterno ->

        if (listaProductos.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(paddingInterno)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No hay productos registrados aún.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(paddingInterno)
                    .padding(horizontal = 12.dp)
            ) {
                items(listaProductos) { producto ->
                    ItemProducto(producto = producto)
                }
            }
        }
    }
}

@Composable
fun ItemProducto(producto: Producto) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = iconoPorTipo(producto.tipo),
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Precio: $${producto.precio}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Tipo: ${producto.tipo}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}