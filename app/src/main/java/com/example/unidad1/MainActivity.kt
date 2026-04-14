package com.example.unidad1

import android.content.Intent // ¡Muy importante para cambiar de pantalla!
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.unidad1.databinding.ActivityMainBinding
import com.example.unidad1.modelo.CuentaMesa
import com.example.unidad1.modelo.ItemMenu
import com.example.unidad1.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val cuentaMesa = CuentaMesa()
    private lateinit var itemPastel: ItemMesa
    private lateinit var itemCazuela: ItemMesa

    private val formatoMoneda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar platos
        itemPastel = ItemMesa(ItemMenu("Pastel de Choclo", 12000), 0)
        itemCazuela = ItemMesa(ItemMenu("Cazuela de Vacuno", 10000), 0)

        cuentaMesa.agregarItem(itemPastel)
        cuentaMesa.agregarItem(itemCazuela)

        // Eventos Pastel
        binding.btnMasPastel.setOnClickListener {
            itemPastel.cantidad++
            actualizarPantalla()
        }
        binding.btnMenosPastel.setOnClickListener {
            if (itemPastel.cantidad > 0) {
                itemPastel.cantidad--
                actualizarPantalla()
            }
        }

        // Eventos Cazuela
        binding.btnMasCazuela.setOnClickListener {
            itemCazuela.cantidad++
            actualizarPantalla()
        }
        binding.btnMenosCazuela.setOnClickListener {
            if (itemCazuela.cantidad > 0) {
                itemCazuela.cantidad--
                actualizarPantalla()
            }
        }

        // Evento Propina
        binding.swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarPantalla()
        }

        // NUEVO: Evento Botón PAGAR -> Viajar a PagoActivity
        binding.btnPagar.setOnClickListener {
            val total = cuentaMesa.calcularTotalConPropina()

            if (total > 0) {
                // Creamos el "Intent" (la intención de ir a otra pantalla)
                val intent = Intent(this, PagoActivity::class.java)

                // Le pasamos el total a la otra pantalla como si fuera un equipaje
                intent.putExtra("TOTAL_ORDEN", total)

                // Iniciamos el viaje
                startActivity(intent)
            } else {
                Toast.makeText(this, "Debe agregar productos para pagar", Toast.LENGTH_SHORT).show()
            }
        }

        actualizarPantalla()
    }

    private fun actualizarPantalla() {
        binding.tvCantidadPastel.text = itemPastel.cantidad.toString()
        binding.tvCantidadCazuela.text = itemCazuela.cantidad.toString()

        val subtotal = cuentaMesa.calcularTotalSinPropina()
        val propina = cuentaMesa.calcularPropina()
        val total = cuentaMesa.calcularTotalConPropina()

        binding.tvSubtotalComida.text = formatoMoneda.format(subtotal)
        binding.tvMontoPropina.text = formatoMoneda.format(propina)
        binding.tvTotalFinal.text = formatoMoneda.format(total)
    }
}