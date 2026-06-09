package ni.edu.uam.pruebasunitariaseinterfaz

import org.junit.Assert.assertEquals
import org.junit.Test

class RetoTareasTest {

    private val gestor = GestorTareas()

    @Test
    fun filtrarCompletadasDevuelveSoloCompletadas() {
        gestor.agregar(Tarea(id = 1, titulo = "A"))
        gestor.agregar(Tarea(id = 2, titulo = "B"))
        gestor.completar(1)

        val completadas = gestor.filtrarCompletadas()

        assertEquals(1, completadas.size)
        assertEquals(1, completadas.first().id)
    }

    @Test
    fun ordenarAlfabeticamenteOrdenaPorTitulo() {
        gestor.agregar(Tarea(id = 1, titulo = "Zapato"))
        gestor.agregar(Tarea(id = 2, titulo = "Arbol"))
        gestor.agregar(Tarea(id = 3, titulo = "Mesa"))

        val ordenadas = gestor.ordenarAlfabeticamente()

        assertEquals("Arbol", ordenadas[0].titulo)
        assertEquals("Mesa", ordenadas[1].titulo)
        assertEquals("Zapato", ordenadas[2].titulo)
    }

    @Test
    fun porcentajeCompletadasCalculaBien() {
        gestor.agregar(Tarea(id = 1, titulo = "A"))
        gestor.agregar(Tarea(id = 2, titulo = "B"))
        gestor.agregar(Tarea(id = 3, titulo = "C"))
        gestor.agregar(Tarea(id = 4, titulo = "D"))
        gestor.completar(1)
        gestor.completar(2) // 2 de 4 = 50%

        assertEquals(50, gestor.porcentajeCompletadas())
    }

    @Test
    fun porcentajeConListaVaciaEsCero() {
        assertEquals(0, gestor.porcentajeCompletadas())
    }
}
