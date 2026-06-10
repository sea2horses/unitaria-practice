package ni.edu.uam.unitariapractice

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class GestorTareasTest {

    private lateinit var gestor: GestorTareas

    @Before
    fun setUp() {
        gestor = GestorTareas()
    }

    @Test
    fun agregarTarea_incrementaLista() {
        gestor.agregarTarea("Tarea 1", "Descripción 1")
        assertEquals(1, gestor.tareas.size)
    }

    @Test
    fun eliminarTarea_desapareceDeLista() {
        gestor.agregarTarea("Tarea 1", "Descripción 1")
        val id = gestor.tareas[0].id
        gestor.eliminarTarea(id)
        assertTrue(gestor.tareas.isEmpty())
    }

    @Test
    fun completarTarea_cambiaEstado() {
        gestor.agregarTarea("Tarea 1", "Descripción 1")
        val id = gestor.tareas[0].id
        gestor.marcarComoCompletada(id)
        assertTrue(gestor.tareas[0].completada)
    }

    @Test
    fun contarTareasPendientes_retornaValorCorrecto() {
        gestor.agregarTarea("Tarea 1", "Descripción 1")
        gestor.agregarTarea("Tarea 2", "Descripción 2")
        gestor.marcarComoCompletada(gestor.tareas[0].id)
        assertEquals(1, gestor.contarTareasPendientes())
    }

    @Test
    fun listaVacia_retornaCeroPendientes() {
        assertEquals(0, gestor.contarTareasPendientes())
    }

    // Prueba Negativa (Actividad 6)
    @Test
    fun eliminarTareaInexistente_noDebeFallar() {
        // En una implementación robusta, esto podría lanzar una excepción si se espera así,
        // pero aquí validamos que la lista no cambie y el sistema sea estable.
        gestor.agregarTarea("Tarea 1", "Descripción 1")
        gestor.eliminarTarea(999) // ID que no existe
        assertEquals(1, gestor.tareas.size)
    }
}
