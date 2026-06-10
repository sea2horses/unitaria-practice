package ni.edu.uam.unitariapractice

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class TareaUITest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun agregarTarea_apareceEnPantalla() {
        // Escribir título
        composeTestRule.onNodeWithTag("InputTitulo").performTextInput("Nueva Tarea UI")
        // Escribir descripción
        composeTestRule.onNodeWithTag("InputDescripcion").performTextInput("Descripción UI")
        // Click en agregar
        composeTestRule.onNodeWithTag("BtnAgregar").performClick()

        // Verificar que aparece en la lista
        composeTestRule.onNodeWithText("Nueva Tarea UI").assertExists()
    }

    @Test
    fun botonAgregar_respondeAlClick() {
        // Simplemente verificar que el botón es clickeable
        composeTestRule.onNodeWithTag("BtnAgregar").assertHasClickAction()
    }

    @Test
    fun eliminarTarea_desapareceDeLista() {
        // Primero agregamos una tarea
        composeTestRule.onNodeWithTag("InputTitulo").performTextInput("Tarea a eliminar")
        composeTestRule.onNodeWithTag("BtnAgregar").performClick()
        
        // Buscamos el botón de eliminar de esa tarea (asumiendo ID 1 si es la primera)
        // O mejor buscamos por tag si lo conocemos, o por ancestro.
        // Dado que el ID es autoincremental, buscaremos el botón que contenga el tag de eliminar.
        composeTestRule.onAllNodesWithTag("BtnEliminar", substring = true)[0].performClick()

        // Verificar que ya no existe
        composeTestRule.onNodeWithText("Tarea a eliminar").assertDoesNotExist()
    }

    @Test
    fun mostrarPendientes_cantidadEsCorrecta() {
        composeTestRule.onNodeWithTag("InputTitulo").performTextInput("Tarea 1")
        composeTestRule.onNodeWithTag("BtnAgregar").performClick()
        composeTestRule.onNodeWithTag("InputTitulo").performTextInput("Tarea 2")
        composeTestRule.onNodeWithTag("BtnAgregar").performClick()

        composeTestRule.onNodeWithTag("TxtPendientes").assertTextContains("Pendientes: 2")
    }

    @Test
    fun campoEntrada_aceptaTexto() {
        val texto = "Texto de prueba"
        composeTestRule.onNodeWithTag("InputTitulo").performTextInput(texto)
        composeTestRule.onNodeWithTag("InputTitulo").assertTextContains(texto)
    }
}
