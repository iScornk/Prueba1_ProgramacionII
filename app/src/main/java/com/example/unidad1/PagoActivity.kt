package com.example.unidad1

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.unidad1.databinding.ActivityPagoBinding
import java.text.NumberFormat
import java.util.Locale

class PagoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPagoBinding
    private var montoOriginal: Int = 0
    private val formatoMoneda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPagoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recuperar el total enviado desde MainActivity
        montoOriginal = intent.getIntExtra("TOTAL_ORDEN", 0)

        actualizarValores(0) // Inicializar con descuento $0

        binding.rgMetodosPago.setOnCheckedChangeListener { _, checkedId ->
            val descuento = if (checkedId == R.id.rbEfectivo) (montoOriginal * 0.15).toInt() else 0
            actualizarValores(descuento)
        }

        binding.btnFinalizar.setOnClickListener {
            Toast.makeText(this, "Pago procesado con éxito", Toast.LENGTH_LONG).show()
            finish() // Volver a la pantalla anterior
        }
    }

    private fun actualizarValores(descuento: Int) {
        binding.tvMontoOriginal.text = "Monto original: ${formatoMoneda.format(montoOriginal)}"
        binding.tvDescuento.text = "Descuento aplicado: ${formatoMoneda.format(descuento)}"
        binding.tvTotalAPagar.text = "TOTAL A PAGAR: ${formatoMoneda.format(montoOriginal - descuento)}"
    }
}