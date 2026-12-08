package com.example.venduni.data

/**
 * Categorías disponibles para los productos.
 * Cada una tiene un emoji que se usa como "ícono" en la interfaz.
 */
data class Categoria(val nombre: String, val emoji: String)

val CATEGORIAS = listOf(
    Categoria("Comida", "🌮"),
    Categoria("Postres", "🍩"),
    Categoria("Bebidas", "🥤"),
    Categoria("Snacks", "🍿"),
    Categoria("Papelería", "✏️"),
    Categoria("Accesorios", "🎒"),
    Categoria("Otros", "🛍️")
)

// Regresa el emoji de una categoría a partir de su nombre
fun emojiDeCategoria(nombreCategoria: String): String =
    CATEGORIAS.find { it.nombre == nombreCategoria }?.emoji ?: "🛍️"
