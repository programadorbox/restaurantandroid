package com.ejemplo.restaurant.model

/**
 * Administra los consumos de una mesa y el cálculo de propina opcional (10%).
 */
class CuentaMesa(
    private val numeroMesa: Int,
    var aceptaPropina: Boolean = true
) {
    private val _items: MutableList<ItemMesa> = mutableListOf()
    val items: List<ItemMesa> get() = _items

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val existente = _items.find { it.itemMenu.nombre == itemMenu.nombre }
        if (existente != null) {
            existente.cantidad = cantidad.coerceAtLeast(0)
        } else {
            _items.add(ItemMesa(itemMenu, cantidad.coerceAtLeast(0)))
        }
    }

    fun agregarItem(itemMesa: ItemMesa) {
        agregarItem(itemMesa.itemMenu, itemMesa.cantidad)
    }

    fun calcularTotalSinPropina(): Int = _items.sumOf { it.calcularSubtotal() }

    fun calcularPropina(): Int {
        if (!aceptaPropina) return 0
        return (calcularTotalSinPropina() * 0.10).toInt()
    }

    fun calcularTotalConPropina(): Int = calcularTotalSinPropina() + calcularPropina()
}
