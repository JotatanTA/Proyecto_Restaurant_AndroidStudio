package com.jotatanta.proyectorestaurant.modelo

// Asocia el Menú con la cantidad de pedido
class ItemMesa (val itemMenu: ItemMenu, var cantidad: Int) {

    // Calcula el precio multiplicado por la cantidad que se pide.

    fun calcularSubtotal(): Int {

        // Convierte el precio de String a Int
        val precioUnitario= itemMenu.precio.toIntOrNull() ?: 0
        return precioUnitario * cantidad

    }

}
