package ni.edu.uam.pruebasunitariaseinterfaz

import org.junit.Assert.assertEquals
import org.junit.Test

// Prueba que FALLA a proposito (Parte IV).
// Por que falla: se agregan 2 tareas, por lo tanto hay 2 pendientes,
//                pero la prueba espera 5.
// Resultado esperado (real): 2 pendientes.
// Como corregir: cambiar el valor esperado de 5 a 2 -> assertEquals(2, ...).
class PruebaNegativaTest {

    @Test
    fun pruebaContarPendientesFallaIntencional() {
        val gestor = GestorTareas()
        gestor.agregar(Tarea(id = 1, titulo = "Tarea 1"))
        gestor.agregar(Tarea(id = 2, titulo = "Tarea 2"))

        // Esperamos 5 a proposito; el gestor devuelve 2 -> la prueba falla
        // con el mensaje: expected:<5> but was:<2>.
        assertEquals(5, gestor.contarPendientes())
    }
}
