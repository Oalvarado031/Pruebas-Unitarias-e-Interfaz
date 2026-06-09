package ni.edu.uam.pruebasunitariaseinterfaz

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test

class PantallaTareasTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // Caso 1: agregar tarea -> aparece en pantalla
    @Test
    fun agregarTareaApareceEnPantalla() {
        composeTestRule.setContent { PantallaTareas() }

        composeTestRule.onNodeWithTag("campoTitulo").performTextInput("Comprar pan")
        composeTestRule.onNodeWithText("Agregar").performClick()

        composeTestRule.onNodeWithText("Comprar pan").assertIsDisplayed()
    }

    // Caso 2: el boton Agregar responde al clic (el contador sube a 1)
    @Test
    fun botonAgregarRespondeAlClic() {
        composeTestRule.setContent { PantallaTareas() }

        composeTestRule.onNodeWithTag("campoTitulo").performTextInput("Estudiar")
        composeTestRule.onNodeWithText("Agregar").performClick()

        composeTestRule.onNodeWithTag("contadorPendientes").assertTextEquals("Pendientes: 1")
    }

    // Caso 3: eliminar tarea -> desaparece de la lista
    @Test
    fun eliminarTareaDesaparece() {
        composeTestRule.setContent { PantallaTareas() }

        composeTestRule.onNodeWithTag("campoTitulo").performTextInput("Lavar ropa")
        composeTestRule.onNodeWithText("Agregar").performClick()

        composeTestRule.onNodeWithText("Eliminar").performClick()

        composeTestRule.onNodeWithText("Lavar ropa").assertDoesNotExist()
    }

    // Caso 4: mostrar pendientes -> la cantidad es correcta
    @Test
    fun mostrarCantidadPendientesCorrecta() {
        composeTestRule.setContent { PantallaTareas() }

        composeTestRule.onNodeWithTag("campoTitulo").performTextInput("Tarea 1")
        composeTestRule.onNodeWithText("Agregar").performClick()
        composeTestRule.onNodeWithTag("campoTitulo").performTextInput("Tarea 2")
        composeTestRule.onNodeWithText("Agregar").performClick()

        composeTestRule.onNodeWithTag("contadorPendientes").assertTextEquals("Pendientes: 2")
    }

    // Caso 5: el campo de entrada acepta texto
    @Test
    fun campoDeEntradaAceptaTexto() {
        composeTestRule.setContent { PantallaTareas() }

        composeTestRule.onNodeWithTag("campoTitulo").performTextInput("Hacer ejercicio")

        composeTestRule.onNodeWithTag("campoTitulo").assertTextContains("Hacer ejercicio")
    }
}
