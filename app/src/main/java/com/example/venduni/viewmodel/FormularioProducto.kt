package com.example.venduni.viewmodel

import com.example.venduni.data.Producto

/**
 * Datos del formulario tal como los escribe el usuario (todo es texto).
 * id = 0 significa que es un producto NUEVO; otro valor significa que se está EDITANDO.
 */
data class FormularioProducto(
    val id: Int = 0,
    val nombreProducto: String = "",
    val descripcion: String = "",
    val precio: String = "",
    val categoria: String = "",
    val nombreVendedor: String = "",
    val telefono: String = "",
    val instagram: String = ""
)

/**
 * Mensajes de error de cada campo. Si un campo es null, no tiene error.
 */
data class ErroresFormulario(
    val nombreProducto: String? = null,
    val descripcion: String? = null,
    val precio: String? = null,
    val categoria: String? = null,
    val nombreVendedor: String? = null,
    val telefono: String? = null,
    val instagram: String? = null
) {
    val hayErrores: Boolean
        get() = listOf(
            nombreProducto, descripcion, precio, categoria,
            nombreVendedor, telefono, instagram
        ).any { it != null }
}

/**
 * Valida los campos obligatorios y sus formatos.
 */
fun validarFormulario(formulario: FormularioProducto): ErroresFormulario {
    val precioNumero = formulario.precio.replace(",", ".").toDoubleOrNull()
    val instagramLimpio = formulario.instagram.trim().removePrefix("@")

    return ErroresFormulario(
        nombreProducto = when {
            formulario.nombreProducto.isBlank() -> "Escribe qué vendes"
            formulario.nombreProducto.trim().length < 3 -> "Mínimo 3 letras"
            else -> null
        },
        descripcion = if (formulario.descripcion.isBlank()) "Agrega una descripción" else null,
        precio = when {
            formulario.precio.isBlank() -> "Escribe el precio"
            precioNumero == null -> "Solo números, ej. 25 o 12.50"
            precioNumero <= 0 -> "El precio debe ser mayor a 0"
            else -> null
        },
        categoria = if (formulario.categoria.isBlank()) "Elige una categoría" else null,
        nombreVendedor = if (formulario.nombreVendedor.isBlank()) "Escribe tu nombre" else null,
        telefono = when {
            formulario.telefono.isBlank() -> "Escribe tu WhatsApp"
            !Regex("^\\d{10}$").matches(formulario.telefono.trim()) -> "Deben ser 10 dígitos"
            else -> null
        },
        // Instagram es opcional: solo se valida si el usuario escribió algo
        instagram = if (instagramLimpio.isNotEmpty() &&
            !Regex("^[A-Za-z0-9._]{1,30}$").matches(instagramLimpio)
        ) "Usuario no válido (letras, números, . y _)" else null
    )
}

// Convierte el formulario (texto) en un Producto listo para guardarse en Room
fun FormularioProducto.aProducto(): Producto = Producto(
    id = id,
    nombreProducto = nombreProducto.trim(),
    descripcion = descripcion.trim(),
    precio = precio.replace(",", ".").toDouble(),
    categoria = categoria,
    nombreVendedor = nombreVendedor.trim(),
    telefono = telefono.trim(),
    instagram = instagram.trim().removePrefix("@")
)

// Convierte un Producto guardado en un formulario (para EDITAR con los datos previos)
fun Producto.aFormulario(): FormularioProducto = FormularioProducto(
    id = id,
    nombreProducto = nombreProducto,
    descripcion = descripcion,
    precio = if (precio % 1.0 == 0.0) precio.toInt().toString() else precio.toString(),
    categoria = categoria,
    nombreVendedor = nombreVendedor,
    telefono = telefono,
    instagram = instagram
)
