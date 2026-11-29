package com.example.exploracioncomponentes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import kotlinx.coroutines.launch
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

// 29. OutlinedTextField
@Composable
fun EjemploOutlinedTextField() {
    var texto by remember { mutableStateOf("") }
    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = texto,
            onValueChange = { texto = it },
            label = { Text("Tu nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("Escribiste: $texto")
    }
}

// 30. Pager (en Compose: HorizontalPager)
@Composable
fun EjemploPager() {
    val estado = rememberPagerState(pageCount = { 3 })
    val colores = listOf(Color(0xFFD0BCFF), Color(0xFFB5E5CF), Color(0xFFFFD6A5))
    HorizontalPager(state = estado, modifier = Modifier.fillMaxSize()) { pagina ->
        Box(
            modifier = Modifier.fillMaxSize().background(colores[pagina]),
            contentAlignment = Alignment.Center
        ) { Text("Página ${pagina + 1} de 3 (desliza)", style = MaterialTheme.typography.headlineSmall) }
    }
}

// 31. Snackbar
@Composable
fun EjemploSnackbar() {
    val snackbarState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarState) }
    ) { padding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Button(onClick = {
                scope.launch {
                    snackbarState.showSnackbar(
                        message = "Mensaje enviado",
                        actionLabel = "Deshacer"
                    )
                }
            }) { Text("Mostrar Snackbar") }
        }
    }
}

// 32. TabRow
@Composable
fun EjemploTabRow() {
    var seleccion by remember { mutableStateOf(0) }
    val titulos = listOf("Música", "Videos", "Fotos")
    Column {
        TabRow(selectedTabIndex = seleccion) {
            titulos.forEachIndexed { index, titulo ->
                Tab(
                    selected = seleccion == index,
                    onClick = { seleccion = index },
                    text = { Text(titulo) }
                )
            }
        }
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Contenido de ${titulos[seleccion]}")
        }
    }
}

// 33. Tooltip
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjemploTooltip() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        TooltipBox(
            positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
            tooltip = { PlainTooltip { Text("Agregar a favoritos") } },
            state = rememberTooltipState()
        ) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Favorite, contentDescription = "Favorito")
            }
        }
    }
}