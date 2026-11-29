package com.example.exploracioncomponentes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 1. LazyColumn
@Composable
fun EjemploLazyColumn() {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(20) { i -> Text("Elemento $i") }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyColumn() { EjemploLazyColumn() }

// 2. LazyRow
@Composable
fun EjemploLazyRow() {
    LazyRow(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(15) { i -> Text("Item $i") }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyRow() { EjemploLazyRow() }

// 3. Surface
@Composable
fun EjemploSurface() {
    Surface(
        modifier = Modifier.padding(16.dp),
        color = Color(0xFFD0BCFF),
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 8.dp
    ) {
        Text("Texto dentro de un Surface", modifier = Modifier.padding(24.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSurface() { EjemploSurface() }

// 4. Scaffold
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjemploScaffold() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Mi Scaffold") }) }
    ) { innerPadding ->
        Text("Contenido principal", modifier = Modifier.padding(innerPadding).padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewScaffold() { EjemploScaffold() }

// 5. Chip (en Material 3: AssistChip y FilterChip)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjemploChip() {
    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        AssistChip(onClick = {}, label = { Text("AssistChip") })
        FilterChip(selected = true, onClick = {}, label = { Text("FilterChip") })
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewChip() { EjemploChip() }