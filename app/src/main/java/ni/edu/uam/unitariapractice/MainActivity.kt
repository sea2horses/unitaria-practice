package ni.edu.uam.unitariapractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ni.edu.uam.unitariapractice.ui.theme.UnitariaPracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitariaPracticeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TareaScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TareaScreen(modifier: Modifier = Modifier, viewModel: TareaViewModel = viewModel()) {
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Gestor de Tareas", style = MaterialTheme.typography.headlineMedium)
        
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título de la tarea") },
            modifier = Modifier.fillMaxWidth().testTag("InputTitulo")
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth().testTag("InputDescripcion")
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                if (titulo.isNotBlank()) {
                    viewModel.agregarTarea(titulo, descripcion)
                    titulo = ""
                    descripcion = ""
                }
            },
            modifier = Modifier.fillMaxWidth().testTag("BtnAgregar")
        ) {
            Text("Agregar Tarea")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Indicador de cantidad y porcentaje (Actividad 3 y Reto 7)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(
                text = "Pendientes: ${viewModel.pendientesCount.value}",
                modifier = Modifier.testTag("TxtPendientes")
            )
            Text(
                text = "Progreso: ${"%.1f".format(viewModel.porcentajeCompletadas.value)}%",
                modifier = Modifier.testTag("TxtPorcentaje")
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Filtros y Ordenamiento (Reto 7)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            FilterButton("Todas", viewModel::filterAll, "BtnFiltroTodas")
            FilterButton("Pend.", viewModel::filterPendientes, "BtnFiltroPendientes")
            FilterButton("Comp.", viewModel::filterCompletadas, "BtnFiltroCompletadas")
            FilterButton("A-Z", viewModel::sortAlfabetico, "BtnSortAZ")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Listado de tareas (Actividad 3)
        LazyColumn(modifier = Modifier.fillMaxSize().testTag("ListaTareas")) {
            items(viewModel.tareas, key = { it.id }) { tarea ->
                TareaItem(
                    tarea = tarea,
                    onCompletar = { viewModel.marcarComoCompletada(tarea.id) },
                    onEliminar = { viewModel.eliminarTarea(tarea.id) }
                )
            }
        }
    }
}

@Composable
fun FilterButton(text: String, onClick: () -> Unit, tag: String) {
    Button(
        onClick = onClick,
        modifier = Modifier.testTag(tag),
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        Text(text, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun TareaItem(tarea: Tarea, onCompletar: () -> Unit, onEliminar: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .testTag("TareaItem_${tarea.id}"),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = tarea.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (tarea.completada) Color.Gray else Color.Black,
                    modifier = Modifier.testTag("TareaTitulo_${tarea.id}")
                )
                Text(text = tarea.descripcion, style = MaterialTheme.typography.bodySmall)
            }
            Row {
                if (!tarea.completada) {
                    IconButton(
                        onClick = onCompletar,
                        modifier = Modifier.testTag("BtnCompletar_${tarea.id}")
                    ) {
                        Text("✔")
                    }
                }
                IconButton(
                    onClick = onEliminar,
                    modifier = Modifier.testTag("BtnEliminar_${tarea.id}")
                ) {
                    Text("🗑")
                }
            }
        }
    }
}
