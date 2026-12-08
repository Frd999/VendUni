package com.example.venduni.data

import kotlinx.coroutines.flow.Flow

/**
 * Repositorio: intermediario entre el ViewModel y la base de datos.
 * El resto de la app le pide los datos al repositorio y no
 * necesita saber que por dentro se usa Room.
 */
class ProductoRepository(private val productoDao: ProductoDao) {

    fun obtenerTodos(): Flow<List<Producto>> = productoDao.obtenerTodos()

    fun obtenerPorId(id: Int): Flow<Producto?> = productoDao.obtenerPorId(id)

    suspend fun insertar(producto: Producto) = productoDao.insertar(producto)

    suspend fun actualizar(producto: Producto) = productoDao.actualizar(producto)

    suspend fun eliminar(producto: Producto) = productoDao.eliminar(producto)
}
