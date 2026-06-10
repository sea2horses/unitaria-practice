package ni.edu.uam.unitariapractice

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class TareaViewModel : ViewModel() {
    private val gestor = GestorTareas()
    private val _tareas = mutableStateListOf<Tarea>()
    val tareas: List<Tarea> get() = _tareas

    private val _pendientesCount = mutableStateOf(0)
    val pendientesCount: State<Int> get() = _pendientesCount

    private val _porcentajeCompletadas = mutableStateOf(0f)
    val porcentajeCompletadas: State<Float> get() = _porcentajeCompletadas

    fun agregarTarea(titulo: String, descripcion: String) {
        if (titulo.isBlank()) return
        gestor.agregarTarea(titulo, descripcion)
        actualizarLista()
    }

    fun eliminarTarea(id: Int) {
        gestor.eliminarTarea(id)
        actualizarLista()
    }

    fun marcarComoCompletada(id: Int) {
        gestor.marcarComoCompletada(id)
        actualizarLista()
    }

    private fun actualizarLista() {
        _tareas.clear()
        _tareas.addAll(gestor.tareas)
        _pendientesCount.value = gestor.contarTareasPendientes()
        _porcentajeCompletadas.value = gestor.obtenerPorcentajeCompletadas()
    }

    fun filterAll() {
        _tareas.clear()
        _tareas.addAll(gestor.tareas)
    }

    fun filterPendientes() {
        _tareas.clear()
        _tareas.addAll(gestor.obtenerTareasPendientes())
    }

    fun filterCompletadas() {
        _tareas.clear()
        _tareas.addAll(gestor.obtenerTareasCompletadas())
    }

    fun sortAlfabetico() {
        _tareas.clear()
        _tareas.addAll(gestor.obtenerTareasOrdenadasAlfabeticamente())
    }
}
