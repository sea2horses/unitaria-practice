package ni.edu.uam.unitariapractice

/**
 * Actividad 1: Clase de modelo Tarea
 */
data class Tarea(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    var completada: Boolean = false
)
