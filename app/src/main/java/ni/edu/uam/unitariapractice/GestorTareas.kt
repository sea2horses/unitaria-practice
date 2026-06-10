package ni.edu.uam.unitariapractice

class GestorTareas {
    private val _tareas = mutableListOf<Tarea>()
    val tareas: List<Tarea> get() = _tareas

    fun agregarTarea(titulo: String, descripcion: String) {
        val id = if (_tareas.isEmpty()) 1 else _tareas.maxByOrNull { it.id }!!.id + 1
        _tareas.add(Tarea(id, titulo, descripcion))
    }

    fun eliminarTarea(id: Int) {
        _tareas.removeIf { it.id == id }
    }

    fun marcarComoCompletada(id: Int) {
        _tareas.find { it.id == id }?.completada = true
    }

    fun obtenerTareasPendientes(): List<Tarea> {
        return _tareas.filter { !it.completada }
    }

    fun contarTareasPendientes(): Int {
        return obtenerTareasPendientes().size
    }

    // Reto Adicional
    fun obtenerTareasCompletadas(): List<Tarea> {
        return _tareas.filter { it.completada }
    }

    fun obtenerTareasOrdenadasAlfabeticamente(): List<Tarea> {
        return _tareas.sortedBy { it.titulo }
    }

    fun obtenerPorcentajeCompletadas(): Float {
        if (_tareas.isEmpty()) return 0f
        return (obtenerTareasCompletadas().size.toFloat() / _tareas.size.toFloat()) * 100
    }
}
