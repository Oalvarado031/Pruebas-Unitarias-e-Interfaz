package ni.edu.uam.pruebasunitariaseinterfaz

// Administra la lista de tareas. Es una clase Kotlin pura (sin Android),
// por eso se puede probar con pruebas unitarias en src/test.
class GestorTareas {

    private val tareas = mutableListOf<Tarea>()

    fun agregar(tarea: Tarea) {
        tareas.add(tarea)
    }

    fun eliminar(id: Int) {
        tareas.removeAll { it.id == id }
    }

    // marca una tarea como completada (crea una copia con completada = true)
    fun completar(id: Int) {
        val indice = tareas.indexOfFirst { it.id == id }
        if (indice >= 0) {
            tareas[indice] = tareas[indice].copy(completada = true)
        }
    }

    fun obtenerTodas(): List<Tarea> = tareas.toList()

    fun obtenerPendientes(): List<Tarea> = tareas.filter { !it.completada }

    fun contarPendientes(): Int = tareas.count { !it.completada }

    // ---- Reto adicional (Actividad 7) ----

    fun filtrarCompletadas(): List<Tarea> = tareas.filter { it.completada }

    fun filtrarPendientes(): List<Tarea> = tareas.filter { !it.completada }

    fun ordenarAlfabeticamente(): List<Tarea> =
        tareas.sortedBy { it.titulo.lowercase() }

    // porcentaje de tareas completadas (0 si no hay tareas)
    fun porcentajeCompletadas(): Int {
        if (tareas.isEmpty()) return 0
        val completadas = tareas.count { it.completada }
        return completadas * 100 / tareas.size
    }
}
