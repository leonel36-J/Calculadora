package com.example.proyectodos

import android.media.RingtoneManager
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNumero1: EditText
    private lateinit var etNumero2: EditText
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNumero1 = findViewById(R.id.etNumero1)
        etNumero2 = findViewById(R.id.etNumero2)
        tvResultado = findViewById(R.id.tvResultado)

        val btnSumar = findViewById<Button>(R.id.btnSumar)
        val btnRestar = findViewById<Button>(R.id.btnRestar)
        val btnMultiplicar = findViewById<Button>(R.id.btnMultiplicar)
        val btnDividir = findViewById<Button>(R.id.btnDividir)

        // Restaurar resultado si rota pantalla
        if (savedInstanceState != null) {
            tvResultado.text = savedInstanceState.getString("resultado")
        }

        btnSumar.setOnClickListener {
            reproducirSonido()
            operar { a, b -> a + b }
        }

        btnRestar.setOnClickListener {
            reproducirSonido()
            operar { a, b -> a - b }
        }

        btnMultiplicar.setOnClickListener {
            reproducirSonido()
            operar { a, b -> a * b }
        }

        btnDividir.setOnClickListener {
            reproducirSonido()
            try {
                val n1 = obtenerNumero(etNumero1)
                val n2 = obtenerNumero(etNumero2)

                if (n2 == 0.0) {
                    tvResultado.text = "⚠ No se puede dividir entre 0"
                } else {
                    mostrarResultado(n1 / n2)
                }

            } catch (e: Exception) {
                tvResultado.text = "⚠ ${e.message}"
            }
        }
    }

    private fun operar(operacion: (Double, Double) -> Double) {
        try {
            val n1 = obtenerNumero(etNumero1)
            val n2 = obtenerNumero(etNumero2)
            val resultado = operacion(n1, n2)
            mostrarResultado(resultado)
        } catch (e: Exception) {
            tvResultado.text = "⚠ ${e.message}"
        }
    }

    private fun obtenerNumero(editText: EditText): Double {
        val texto = editText.text.toString()

        if (texto.isEmpty()) {
            throw Exception("Campo vacío")
        }

        if (texto.count { it == '.' } > 1) {
            throw Exception("Solo se permite un punto decimal")
        }

        return texto.toDouble()
    }

    private fun mostrarResultado(valor: Double) {
        if (valor % 1 == 0.0) {
            tvResultado.text = "Resultado: ${valor.toInt()}"
        } else {
            tvResultado.text = "Resultado: $valor"
        }
    }

    private fun reproducirSonido() {
        val notification: Uri =
            RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        val ringtone =
            RingtoneManager.getRingtone(applicationContext, notification)
        ringtone.play()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("resultado", tvResultado.text.toString())
    }
}