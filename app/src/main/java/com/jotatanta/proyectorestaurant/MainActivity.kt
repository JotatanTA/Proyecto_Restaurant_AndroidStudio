package com.jotatanta.proyectorestaurant

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.jotatanta.proyectorestaurant.modelo.CuentaMesa
import com.jotatanta.proyectorestaurant.modelo.ItemMenu
import com.jotatanta.proyectorestaurant.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Instancias de las clases modelo (platillos y cuenta de la mesa)
        val pastelDeChoclo = ItemMenu("Pastel de Choclo", "12000")
        val cazuela = ItemMenu("Cazuela", "10000")

        val itemPastel = ItemMesa(pastelDeChoclo, 0)
        val itemCazuela = ItemMesa(cazuela, 0)

        val cuentaMesa = CuentaMesa(1)
        cuentaMesa.agregarItem(itemPastel)
        cuentaMesa.agregarItem(itemCazuela)

        // 2. Recuperación de los controles desde activity_main.xml
        val etCantidadPastel = findViewById<EditText>(R.id.etCantidadPastel)
        val tvSubtotalPastel = findViewById<TextView>(R.id.tvSubtotalPastel)
        val etCantidadCazuela = findViewById<EditText>(R.id.etCantidadCazuela)
        val tvSubtotalCazuela = findViewById<TextView>(R.id.tvSubtotalCazuela)
        val swPropina = findViewById<Switch>(R.id.swPropina)
        val tvMontoComida = findViewById<TextView>(R.id.tvMontoComida)
        val tvMontoPropina = findViewById<TextView>(R.id.tvMontoPropina)
        val tvMontoTotal = findViewById<TextView>(R.id.tvMontoTotal)

        // 3. Configuración del formato de moneda para pesos sin decimales.
        val formatoPesos = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))
        formatoPesos.maximumFractionDigits = 0

        // 4. Función para calcular y mostrar los montos actualizados en pantalla
        fun actualizarMontos() {
            tvSubtotalPastel.text = formatoPesos.format(itemPastel.calcularSubtotal())
            tvSubtotalCazuela.text = formatoPesos.format(itemCazuela.calcularSubtotal())
            tvMontoComida.text = formatoPesos.format(cuentaMesa.calcularTotalSinPropina())
            tvMontoPropina.text = formatoPesos.format(cuentaMesa.calcularPropina())
            tvMontoTotal.text = formatoPesos.format(cuentaMesa.calcularTotalConPropina())
        }

        // Muestra los montos iniciales ($0) al abrir la aplicación
        actualizarMontos()

        // 5. Gestión de evento para Pastel de Choclo.
        etCantidadPastel.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                // Convierte el texto ingresado a entero.
                itemPastel.cantidad = s.toString().toIntOrNull() ?: 0
                actualizarMontos()
            }
        })

        // 6. Gestión de evento para Cazuela
        etCantidadCazuela.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                // Si queda vacío usa 0 por defecto
                itemCazuela.cantidad = s.toString().toIntOrNull() ?: 0
                actualizarMontos()
            }
        })

        // 7. Gestión de evento CheckedChange para el Switch de propina
        swPropina.setOnCheckedChangeListener { _, isChecked ->
            // Actualiza si el cliente acepta la propina y recalcula los totales
            cuentaMesa.aceptaPropina = isChecked
            actualizarMontos()
        }
    }
}
