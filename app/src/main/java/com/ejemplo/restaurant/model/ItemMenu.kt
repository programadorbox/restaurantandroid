package com.ejemplo.restaurant.model

/**
 * Representa un plato disponible en la carta del restaurante.
 * Se mantiene el precio como String para alinearse con el diagrama sugerido,
 * exponiendo un helper numérico seguro para cálculos.
 */
data class ItemMenu(
    val nombre: String,
    val precio: String
) {
    fun precioEntero(): Int = precio.filter { it.isDigit() }.toIntOrNull() ?: 0
}
