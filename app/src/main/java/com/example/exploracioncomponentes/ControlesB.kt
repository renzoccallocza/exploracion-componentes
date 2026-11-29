package com.example.exploracioncomponentes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

// 23. BottomNavigation (en Material 3: NavigationBar)
@Composable
fun EjemploBottomNavigation() {
    var seleccion by remember { mutableStateOf(0) }
    val items = listOf(
        "Inicio" to Icons.Default.Home,
        "Favoritos" to Icons.Default.Favorite,
        "Ajustes" to Icons.Default.Settings
    )
    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEachIndexed { index, (nombre, icono) ->
                    NavigationBarItem(
                        selected = seleccion == index,
                        onClick = { seleccion = index },
                        icon = { Icon(icono, contentDescription = nombre) },
                        label = { Text(nombre) }
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentAlignment = Alignment.Center
        ) { Text("Pantalla: ${items[seleccion].first}") }
    }
}

// 24. Dialog
@Composable
fun EjemploDialog() {
    var mostrar by remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Button(onClick = { mostrar = true }) { Text("Mostrar Dialog") }
    }
    if (mostrar) {
        Dialog(onDismissRequest = { mostrar = false }) {
            Card(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("Dialog personalizado", style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("A diferencia de AlertDialog, aquí diseñas todo el contenido.")
                    Spacer(modifier = Modifier.height(16.dp))
                    TextButton(onClick = { mostrar = false }) { Text("Cerrar") }
                }
            }
        }
    }
}

// 25. Divider (en Material 3: HorizontalDivider)
@Composable
fun EjemploDivider() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Sección 1")
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 12.dp),
            thickness = 2.dp,
            color = Color(0xFF6200EE)
        )
        Text("Sección 2")
    }
}

// 26. DropDownMenu (en Compose: DropdownMenu)
@Composable
fun EjemploDropdownMenu() {
    var expandido by remember { mutableStateOf(false) }
    var opcion by remember { mutableStateOf("Selecciona una opción") }
    Box(modifier = Modifier.padding(16.dp)) {
        Button(onClick = { expandido = true }) { Text(opcion) }
        DropdownMenu(expanded = expandido, onDismissRequest = { expandido = false }) {
            listOf("Opción 1", "Opción 2", "Opción 3").forEach { texto ->
                DropdownMenuItem(
                    text = { Text(texto) },
                    onClick = {
                        opcion = texto
                        expandido = false
                    }
                )
            }
        }
    }
}

// 27. LazyVerticalGrid (columnas adaptativas)
@Composable
fun EjemploLazyVerticalGrid() {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 100.dp),
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(30) { i ->
            Card {
                Box(
                    modifier = Modifier.height(80.dp).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) { Text("Celda $i") }
            }
        }
    }
}

// 28. NavigationRail
@Composable
fun EjemploNavigationRail() {
    var seleccion by remember { mutableStateOf(0) }
    val items = listOf(
        "Inicio" to Icons.Default.Home,
        "Favoritos" to Icons.Default.Favorite,
        "Ajustes" to Icons.Default.Settings
    )
    Row(modifier = Modifier.fillMaxSize()) {
        NavigationRail {
            items.forEachIndexed { index, (nombre, icono) ->
                NavigationRailItem(
                    selected = seleccion == index,
                    onClick = { seleccion = index },
                    icon = { Icon(icono, contentDescription = nombre) },
                    label = { Text(nombre) }
                )
            }
        }
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Pantalla: ${items[seleccion].first}")
        }
    }
}