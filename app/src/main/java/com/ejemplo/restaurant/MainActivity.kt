package com.ejemplo.restaurant

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.ejemplo.restaurant.model.CuentaMesa
import com.ejemplo.restaurant.model.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val formatoCLP: NumberFormat = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")).apply {
        maximumFractionDigits = 0
    }

    private val pastelChoclo = ItemMenu("Pastel de Choclo", "12000")
    private val cazuela = ItemMenu("Cazuela", "10000")
    private val cuentaMesa = CuentaMesa(numeroMesa = 1, aceptaPropina = true)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etCantPastel = findViewById<EditText>(R.id.etCantPastel)
        val etCantCazuela = findViewById<EditText>(R.id.etCantCazuela)
        val tvSubtotalPastel = findViewById<TextView>(R.id.tvSubtotalPastel)
        val tvSubtotalCazuela = findViewById<TextView>(R.id.tvSubtotalCazuela)
        val swPropina = findViewById<Switch>(R.id.swPropina)
        val tvTotalComida = findViewById<TextView>(R.id.tvTotalComida)
        val tvMontoPropina = findViewById<TextView>(R.id.tvMontoPropina)
        val tvTotalFinal = findViewById<TextView>(R.id.tvTotalFinal)

        fun actualizarVista() {
            val cantPastel = etCantPastel.text.toString().toIntOrNull() ?: 0
            val cantCazuela = etCantCazuela.text.toString().toIntOrNull() ?: 0

            cuentaMesa.agregarItem(pastelChoclo, cantPastel)
            cuentaMesa.agregarItem(cazuela, cantCazuela)
            cuentaMesa.aceptaPropina = swPropina.isChecked

            val subtotalPastel = pastelChoclo.precioEntero() * cantPastel.coerceAtLeast(0)
            val subtotalCazuela = cazuela.precioEntero() * cantCazuela.coerceAtLeast(0)

            tvSubtotalPastel.text = formatoCLP.format(subtotalPastel)
            tvSubtotalCazuela.text = formatoCLP.format(subtotalCazuela)
            tvTotalComida.text = formatoCLP.format(cuentaMesa.calcularTotalSinPropina())
            tvMontoPropina.text = formatoCLP.format(cuentaMesa.calcularPropina())
            tvTotalFinal.text = formatoCLP.format(cuentaMesa.calcularTotalConPropina())
        }

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = actualizarVista()
            override fun afterTextChanged(s: Editable?) = Unit
        }

        etCantPastel.addTextChangedListener(watcher)
        etCantCazuela.addTextChangedListener(watcher)
        swPropina.setOnCheckedChangeListener { _, _ -> actualizarVista() }

        actualizarVista()
    }
}