package com.iesvdc.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class DadosActivity : AppCompatActivity() {

    private var tirando = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dados)

        val btnCubilete = findViewById<ImageButton>(R.id.btnCubilete)
        val ivDado1 = findViewById<ImageView>(R.id.ivDado1)
        val ivDado2 = findViewById<ImageView>(R.id.ivDado2)
        val tvResultado = findViewById<TextView>(R.id.tvResultadoDados)
        val ivCarta = findViewById<ImageView>(R.id.ivCartaResultado)
        val btnVolver = findViewById<Button>(R.id.btnVolverDesdeDados)

        val segundos = intent.getIntExtra("SEGUNDOS_DADOS", 1)
        val dadosDobles = intent.getBooleanExtra("DADOS_DOBLES", false)

        ivDado2.visibility = if (dadosDobles) View.VISIBLE else View.GONE

        btnCubilete.setOnClickListener {
            if (tirando) return@setOnClickListener
            tirando = true
            btnCubilete.isEnabled = false
            ivCarta.setImageResource(R.drawable.carta_reverso)

            Thread {
                val pasos = segundos * 4
                for (i in 0 until pasos) {
                    val d1 = Random.nextInt(1, 7)
                    val d2 = Random.nextInt(1, 7)
                    runOnUiThread {
                        ivDado1.setImageResource(drawableDado(d1))
                        if (dadosDobles) ivDado2.setImageResource(drawableDado(d2))
                    }
                    Thread.sleep(250)
                }

                val r1 = Random.nextInt(1, 7)
                val r2 = if (dadosDobles) Random.nextInt(1, 7) else 0
                val total = r1 + r2

                runOnUiThread {
                    ivDado1.setImageResource(drawableDado(r1))
                    if (dadosDobles) ivDado2.setImageResource(drawableDado(r2))
                    tvResultado.text = total.toString()
                    ivCarta.setImageResource(cartaSegunPuntos(total, dadosDobles))
                    btnCubilete.isEnabled = true
                    tirando = false
                }
            }.start()
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }

    private fun drawableDado(n: Int): Int {
        return when (n) {
            1 -> R.drawable.dado1
            2 -> R.drawable.dado2
            3 -> R.drawable.dado3
            4 -> R.drawable.dado4
            5 -> R.drawable.dado5
            else -> R.drawable.dado6
        }
    }

    private fun cartaSegunPuntos(puntos: Int, doble: Boolean): Int {
        val max = if (doble) 12 else 6
        val pct = (puntos * 100) / max
        return when {
            pct <= 35 -> R.drawable.carta_baja
            pct <= 75 -> R.drawable.carta_media
            else -> R.drawable.carta_alta
        }
    }
}