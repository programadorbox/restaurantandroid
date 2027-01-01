package com.ejemplo.restaurant.model

/**
 * Asocia un plato de la carta con la cantidad pedida en la mesa.
 */
class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int = 0
) {
    fun calcularSubtotal(): Int {
        val cantidadSegura = cantidad.coerceAtLeast(0)
        return itemMenu.precioEntero() * cantidadSegura
    }
}
