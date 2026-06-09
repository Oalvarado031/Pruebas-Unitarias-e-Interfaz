package ni.edu.uam.pruebasunitariaseinterfaz

// Modelo de una tarea. El estado se guarda como un booleano:
// completada = true  -> Completada
// completada = false -> Pendiente
data class Tarea(
    val id: Int,
    val titulo: String,
    val descripcion: String = "",
    val completada: Boolean = false
)
