package com.example.venduni.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object): aquí se definen las operaciones CRUD
 * que se pueden hacer sobre la tabla "productos".
 */
@Dao
interface ProductoDao {

    // READ: todos los productos, del más nuevo al más viejo.
    // Flow hace que la lista se actualice sola cuando cambian los datos.
    @Query("SELECT * FROM productos ORDER BY id DESC")
    fun obtenerTodos(): Flow<List<Producto>>

    // READ: un solo producto por su id (para el detalle y para editar)
    @Query("SELECT * FROM productos WHERE id = :id")
    fun obtenerPorId(id: Int): Flow<Producto?>

    // CREATE
    @Insert
    suspend fun insertar(producto: Producto)

    // UPDATE
    @Update
    suspend fun actualizar(producto: Producto)

    // DELETE
    @Delete
    suspend fun eliminar(producto: Producto)
}
