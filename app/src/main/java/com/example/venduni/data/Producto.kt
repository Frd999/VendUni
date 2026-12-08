package com.example.venduni.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad (tabla) de la base de datos.
 * Cada objeto Producto es una fila de la tabla "productos".
 */
@Entity(tableName = "productos")
data class Producto(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,               // Room asigna el id automáticamente
    val nombreProducto: String,    // Ej. "Helados de garrafa"
    val descripcion: String,       // Sabores, tamaños, horario, etc.
    val precio: Double,            // Precio en pesos
    val categoria: String,         // Comida, Postres, Bebidas, Papelería, Otros
    val nombreVendedor: String,    // Quién vende
    val telefono: String,          // WhatsApp (10 dígitos)
    val instagram: String = ""     // Opcional
)
