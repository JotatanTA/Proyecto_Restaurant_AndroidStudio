package com.jotatanta.proyectorestaurant.modelo

// Gestiona los pedidos en una mesa y calcula los totales
class CuentaMesa(val mesa: Int) {

    // Lista mutable para almacenar lo consumido en la mesa
    private val _items: MutableList<ItemMesa> = mutableListOf()

    // Indica si el cliente acepta el 10% de propina
    var aceptaPropina: Boolean = true

    // Agrega un pedido creando el objeto ItemMesa a partir de ItemMenu y cantidad
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val nuevoItem = ItemMesa(itemMenu, cantidad)
        _items.add(nuevoItem)
    }

    // Agrega directamente un objeto ItemMesa ya creado a la lista
    fun agregarItem(itemMesa: ItemMesa) {
        _items.add(itemMesa)
    }

    // Suma el subtotal de todos los pedidos de la mesa
    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in _items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    // Calcula el 10% de propina si el cliente la acepta
    fun calcularPropina(): Int {
        return if (aceptaPropina) {
            (calcularTotalSinPropina() * 0.10).toInt()
        } else {
            0
        }
    }

    // Suma el total de la comida más la propina
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}
