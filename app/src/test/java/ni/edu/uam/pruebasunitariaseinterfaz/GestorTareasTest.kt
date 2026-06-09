package ni.edu.uam.pruebasunitariaseinterfaz

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GestorTareasTest {

    private val gestor = GestorTareas()

    // Caso 1: agregar una tarea -> la lista incrementa en uno
    @Test
    fun agregarTareaIncrementaLista() {
        gestor.agregar(Tarea(id = 1, titulo = "Estudiar"))
        assertEquals(1, gestor.obtenerTodas().size)
    }

    // Caso 2: eliminar una tarea -> desaparece de la lista
    @Test
    fun eliminarTareaLaQuitaDeLaLista() {
        gestor.agregar(Tarea(id = 1, titulo = "Estudiar"))
        gestor.agregar(Tarea(id = 2, titulo = "Comprar"))

        gestor.eliminar(1)

        assertEquals(1, gestor.obtenerTodas().size)
        assertFalse(gestor.obtenerTodas().any { it.id == 1 })
    }

    // Caso 3: completar una tarea -> el estado cambia a completada
    @Test
    fun completarTareaCambiaEstado() {
        gestor.agregar(Tarea(id = 1, titulo = "Estudiar"))

        gestor.completar(1)

        val tarea = gestor.obtenerTodas().first { it.id == 1 }
        assertTrue(tarea.completada)
    }

    // Caso 4: contar tareas pendientes -> retorna el valor correcto
    @Test
    fun contarPendientesRetornaValorCorrecto() {
        gestor.agregar(Tarea(id = 1, titulo = "Estudiar"))
        gestor.agregar(Tarea(id = 2, titulo = "Comprar"))
        gestor.agregar(Tarea(id = 3, titulo = "Lavar"))

        gestor.completar(2) // queda 1 completada y 2 pendientes

        assertEquals(2, gestor.contarPendientes())
    }

    // Caso 5: lista vacia -> retorna cero pendientes
    @Test
    fun listaVaciaRetornaCeroPendientes() {
        assertEquals(0, gestor.contarPendientes())
    }

    // Extra: obtenerPendientes solo devuelve las no completadas
    @Test
    fun obtenerPendientesExcluyeCompletadas() {
        gestor.agregar(Tarea(id = 1, titulo = "Estudiar"))
        gestor.agregar(Tarea(id = 2, titulo = "Comprar"))
        gestor.completar(1)

        val pendientes = gestor.obtenerPendientes()

        assertEquals(1, pendientes.size)
        assertEquals(2, pendientes.first().id)
    }
}
