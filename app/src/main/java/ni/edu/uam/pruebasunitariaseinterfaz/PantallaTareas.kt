package ni.edu.uam.pruebasunitariaseinterfaz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

@Composable
fun PantallaTareas(modifier: Modifier = Modifier) {
    val gestor = remember { GestorTareas() }

    var titulo by remember { mutableStateOf("") }
    var tareas by remember { mutableStateOf(gestor.obtenerTodas()) }
    var siguienteId by remember { mutableIntStateOf(1) }
    var filtro by remember { mutableStateOf("todas") } // todas / pendientes / completadas

    // lista que realmente se muestra segun el filtro seleccionado
    val tareasMostradas = when (filtro) {
        "pendientes" -> tareas.filter { !it.completada }
        "completadas" -> tareas.filter { it.completada }
        else -> tareas
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Gestión de Tareas",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(12.dp))

        // Campo de titulo + boton Agregar
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text("Título de la tarea") },
                singleLine = true,
                modifier = Modifier
                    .weight(1f)
                    .testTag("campoTitulo")
            )
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = {
                    if (titulo.isNotBlank()) {
                        gestor.agregar(Tarea(id = siguienteId, titulo = titulo.trim()))
                        siguienteId++
                        titulo = ""
                        tareas = gestor.obtenerTodas()
                    }
                }
            ) {
                Text("Agregar")
            }
        }

        Spacer(Modifier.height(12.dp))

        // Contador de pendientes y porcentaje (reto)
        Text(
            "Pendientes: ${gestor.contarPendientes()}",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.testTag("contadorPendientes")
        )
        Text(
            "Completadas: ${gestor.porcentajeCompletadas()}%",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.testTag("porcentaje")
        )

        Spacer(Modifier.height(8.dp))

        // Filtros y orden (reto)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { filtro = "todas" }) { Text("Todas") }
            OutlinedButton(onClick = { filtro = "pendientes" }) { Text("Pendientes") }
            OutlinedButton(onClick = { filtro = "completadas" }) { Text("Completadas") }
        }
        OutlinedButton(onClick = { tareas = gestor.ordenarAlfabeticamente() }) {
            Text("Ordenar A-Z")
        }

        Spacer(Modifier.height(8.dp))

        // Listado de tareas
        LazyColumn(
            modifier = Modifier.testTag("listaTareas"),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(tareasMostradas, key = { it.id }) { tarea ->
                FilaTarea(
                    tarea = tarea,
                    onCompletar = {
                        gestor.completar(tarea.id)
                        tareas = gestor.obtenerTodas()
                    },
                    onEliminar = {
                        gestor.eliminar(tarea.id)
                        tareas = gestor.obtenerTodas()
                    }
                )
            }
        }
    }
}

@Composable
private fun FilaTarea(
    tarea: Tarea,
    onCompletar: () -> Unit,
    onEliminar: () -> Unit
) {
    Card(Modifier.fillMaxWidth()) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    tarea.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    // si esta completada, se muestra tachada
                    textDecoration = if (tarea.completada) TextDecoration.LineThrough else null
                )
                Text(
                    if (tarea.completada) "Completada" else "Pendiente",
                    style = MaterialTheme.typography.labelSmall
                )
            }
            if (!tarea.completada) {
                OutlinedButton(onClick = onCompletar) { Text("Completar") }
                Spacer(Modifier.width(4.dp))
            }
            OutlinedButton(onClick = onEliminar) { Text("Eliminar") }
        }
    }
}
