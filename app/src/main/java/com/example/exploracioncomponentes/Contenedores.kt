package com.example.exploracioncomponentes

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.BackdropScaffold
import androidx.compose.material.BackdropValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.rememberBackdropScaffoldState
import androidx.compose.ui.Alignment
import androidx.constraintlayout.compose.ConstraintLayout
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

// 6. Grid (en Compose: LazyVerticalGrid)
@Composable
fun EjemploGrid() {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(18) { i ->
            Surface(color = Color(0xFFD0BCFF), shape = RoundedCornerShape(8.dp)) {
                Box(modifier = Modifier.height(80.dp).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text("$i")
                }
            }
        }
    }
}

// 7. ConstraintLayout
@Composable
fun EjemploConstraintLayout() {
    ConstraintLayout(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        val (titulo, boton) = createRefs()
        Text(
            "Título anclado arriba",
            modifier = Modifier.constrainAs(titulo) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }
        )
        Button(
            onClick = {},
            modifier = Modifier.constrainAs(boton) {
                top.linkTo(titulo.bottom, margin = 16.dp)
                end.linkTo(parent.end)
            }
        ) { Text("Anclado a la derecha") }
    }
}

// 8. BackdropScaffold (Material 2)
@OptIn(ExperimentalMaterialApi::class)
@Composable
fun EjemploBackdropScaffold() {
    val estado = rememberBackdropScaffoldState(BackdropValue.Concealed)
    BackdropScaffold(
        scaffoldState = estado,
        appBar = {
            androidx.compose.material.TopAppBar(
                title = { androidx.compose.material.Text("Backdrop") }
            )
        },
        backLayerContent = {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Capa trasera")
            }
        },
        frontLayerContent = {
            Text("Capa frontal (desliza hacia abajo)", modifier = Modifier.padding(16.dp))
        },
        peekHeight = 120.dp
    )
}

// 9. FlowRow
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EjemploFlowRow() {
    FlowRow(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(15) { i -> AssistChip(onClick = {}, label = { Text("Etiqueta $i") }) }
    }
}

// 10. FlowColumn
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EjemploFlowColumn() {
    FlowColumn(
        modifier = Modifier.padding(16.dp).height(300.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(12) { i -> AssistChip(onClick = {}, label = { Text("Item $i") }) }
    }
}