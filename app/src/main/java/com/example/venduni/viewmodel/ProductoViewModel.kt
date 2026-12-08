package com.example.venduni.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.venduni.data.Producto
import com.example.venduni.data.ProductoRepository
import com.example.venduni.data.VendUniDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel: contiene la lógica de la app.
 * Las pantallas le piden cosas al ViewModel, el ViewModel valida
 * y le pide al repositorio que guarde o lea en la base de datos.
 */
class ProductoViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio: ProductoRepository

    // Lista de productos que observa la pantalla de inicio (READ)
    val productos: StateFlow<List<Producto>>

    init {
        val dao = VendUniDatabase.obtenerBaseDeDatos(application).productoDao()
        repositorio = ProductoRepository(dao)
        productos = repositorio.obtenerTodos()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    }

    // READ de un solo producto (detalle y edición)
    fun obtenerProducto(id: Int): Flow<Producto?> = repositorio.obtenerPorId(id)

    /**
     * CREATE o UPDATE.
     * Primero valida; si hay errores los regresa y NO guarda nada.
     * Si todo está bien, guarda en segundo plano y avisa con onExito u onError.
     */
    fun guardarProducto(
        formulario: FormularioProducto,
        onExito: () -> Unit,
        onError: (String) -> Unit
    ): ErroresFormulario {
        val errores = validarFormulario(formulario)
        if (errores.hayErrores) return errores

        viewModelScope.launch {
            try {
                val producto = formulario.aProducto()
                if (formulario.id == 0) {
                    repositorio.insertar(producto)     // nuevo
                } else {
                    repositorio.actualizar(producto)   // edición
                }
                onExito()
            } catch (e: Exception) {
                onError("No se pudo guardar el producto. Intenta de nuevo.")
            }
        }
        return errores
    }

    // DELETE
    fun eliminarProducto(
        producto: Producto,
        onExito: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                repositorio.eliminar(producto)
                onExito()
            } catch (e: Exception) {
                onError("No se pudo eliminar el producto.")
            }
        }
    }
}
