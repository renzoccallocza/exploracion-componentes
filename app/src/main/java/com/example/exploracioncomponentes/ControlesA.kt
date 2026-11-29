package com.example.exploracioncomponentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


// 11. AlertDialog
@Composable
fun EjemploAlertDialog() {
    var mostrar by remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Button(onClick = { mostrar = true }) { Text("Mostrar AlertDialog") }
    }
    if (mostrar) {
        AlertDialog(
            onDismissRequest = { mostrar = false },
            title = { Text("Título") },
            text = { Text("¿Deseas continuar con la acción?") },
            confirmButton = { TextButton(onClick = { mostrar = false }) { Text("Aceptar") } },
            dismissButton = { TextButton(onClick = { mostrar = false }) { Text("Cancelar") } }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertDialog() { EjemploAlertDialog() }

// 12. Card
@Composable
fun EjemploCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Título de la tarjeta", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Contenido de ejemplo dentro de una Card.")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCard() { EjemploCard() }

// 13. Checkbox
@Composable
fun EjemploCheckbox() {
    var marcado by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = marcado, onCheckedChange = { marcado = it })
        Text(if (marcado) "Marcado" else "Sin marcar")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCheckbox() { EjemploCheckbox() }

// 14. FloatingActionButton
@Composable
fun EjemploFab() {
    var clics by remember { mutableStateOf(0) }
    Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Clics en el FAB: $clics", modifier = Modifier.align(Alignment.Center))
        FloatingActionButton(
            onClick = { clics++ },
            modifier = Modifier.align(Alignment.BottomEnd)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Agregar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFab() { EjemploFab() }

// 15. Icon
@Composable
fun EjemploIcon() {
    Icon(
        imageVector = Icons.Default.Favorite,
        contentDescription = "Favorito",
        tint = Color.Red,
        modifier = Modifier.padding(16.dp).size(64.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewIcon() { EjemploIcon() }

// 16. Image
@Composable
fun EjemploImagen() {
    Image(
        painter = painterResource(id = R.drawable.ic_launcher_foreground),
        contentDescription = "Imagen de ejemplo",
        modifier = Modifier.padding(16.dp).size(150.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewImagen() { EjemploImagen() }

// 17. ProgressBar (LinearProgressIndicator y CircularProgressIndicator)
@Composable
fun EjemploProgress() {
    var progreso by remember { mutableStateOf(0.3f) }
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        LinearProgressIndicator(progress = { progreso }, modifier = Modifier.fillMaxWidth())
        CircularProgressIndicator()
        Button(onClick = { progreso = if (progreso >= 1f) 0f else progreso + 0.1f }) {
            Text("Avanzar: ${(progreso * 100).toInt()}%")
        }
    }
}

// 18. RadioButton
@Composable
fun EjemploRadioButton() {
    var opcion by remember { mutableStateOf("Kotlin") }
    Column(modifier = Modifier.padding(16.dp)) {
        listOf("Kotlin", "Java", "Dart").forEach { lenguaje ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = opcion == lenguaje, onClick = { opcion = lenguaje })
                Text(lenguaje)
            }
        }
        Text("Seleccionado: $opcion")
    }
}

// 19. Slider
@Composable
fun EjemploSlider() {
    var valor by remember { mutableStateOf(0.5f) }
    Column(modifier = Modifier.padding(16.dp)) {
        Slider(value = valor, onValueChange = { valor = it }, valueRange = 0f..1f)
        Text("Valor: ${"%.2f".format(valor)}")
    }
}

// 20. Spacer
@Composable
fun EjemploSpacer() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Texto arriba", modifier = Modifier.background(Color(0xFFD0BCFF)))
        Spacer(modifier = Modifier.height(48.dp))
        Text("Texto abajo (48.dp de separación)", modifier = Modifier.background(Color(0xFFD0BCFF)))
    }
}

// 21. Switch
@Composable
fun EjemploSwitch() {
    var activo by remember { mutableStateOf(false) }
    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Switch(checked = activo, onCheckedChange = { activo = it })
        Spacer(modifier = Modifier.width(8.dp))
        Text(if (activo) "Activado" else "Desactivado")
    }
}

// 22. TopAppBar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjemploTopAppBar() {
    Column {
        TopAppBar(
            title = { Text("Mi TopAppBar") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
        Text("Contenido debajo de la barra", modifier = Modifier.padding(16.dp))
    }
}