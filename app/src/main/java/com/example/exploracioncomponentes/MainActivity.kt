package com.example.exploracioncomponentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.exploracioncomponentes.ui.theme.ExploracionComponentesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExploracionComponentesTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Explorador()
                }
            }
        }
    }
}

@Composable
fun Explorador() {
    val componentes = mapOf<String, @Composable () -> Unit>(
        "LazyColumn" to { EjemploLazyColumn() },
        "LazyRow" to { EjemploLazyRow() },
        "Surface" to { EjemploSurface() },
        "Scaffold" to { EjemploScaffold() },
        "Chip" to { EjemploChip() },
        "Grid" to { EjemploGrid() },
        "ConstraintLayout" to { EjemploConstraintLayout() },
        "BackdropScaffold" to { EjemploBackdropScaffold() },
        "FlowRow" to { EjemploFlowRow() },
        "FlowColumn" to { EjemploFlowColumn() },
        "AlertDialog" to { EjemploAlertDialog() },
        "Card" to { EjemploCard() },
        "Checkbox" to { EjemploCheckbox() },
        "FloatingActionButton" to { EjemploFab() },
        "Icon" to { EjemploIcon() },
        "Image" to { EjemploImagen() },
        "ProgressBar" to { EjemploProgress() },
        "RadioButton" to { EjemploRadioButton() },
        "Slider" to { EjemploSlider() },
        "Spacer" to { EjemploSpacer() },
        "Switch" to { EjemploSwitch() },
        "TopAppBar" to { EjemploTopAppBar() },
        "BottomNavigation" to { EjemploBottomNavigation() },
        "Dialog" to { EjemploDialog() },
        "Divider" to { EjemploDivider() },
        "DropDownMenu" to { EjemploDropdownMenu() },
        "LazyVerticalGrid" to { EjemploLazyVerticalGrid() },
        "NavigationRail" to { EjemploNavigationRail() },
        "OutlinedTextField" to { EjemploOutlinedTextField() },
        "Pager" to { EjemploPager() },
        "Snackbar" to { EjemploSnackbar() },
        "TabRow" to { EjemploTabRow() },
        "Tooltip" to { EjemploTooltip() }
    )

    var seleccionado by remember { mutableStateOf<String?>(null) }

    BackHandler(enabled = seleccionado != null) { seleccionado = null }

    Box(modifier = Modifier.fillMaxSize().safeDrawingPadding()) {
        val actual = seleccionado
        if (actual == null) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(componentes.keys.toList()) { nombre ->
                    Button(
                        onClick = { seleccionado = nombre },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(nombre) }
                }
            }
        } else {
            componentes[actual]?.invoke()
        }
    }
}