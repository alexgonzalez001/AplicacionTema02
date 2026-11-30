package com.iesvdc.myapplication

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.AlarmClock
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val pbCarga = findViewById<ProgressBar>(R.id.pbCargaMain)
        val contenedor = findViewById<ConstraintLayout>(R.id.contenedorPrincipal)
        val tvFecha = findViewById<TextView>(R.id.tvCumpleMain)

        val btnLlamada = findViewById<Button>(R.id.btnLlamada)
        val btnURL = findViewById<Button>(R.id.btnURL)
        val btnTiempo = findViewById<Button>(R.id.btnTiempo)
        val btnAlarma = findViewById<Button>(R.id.btnAlarma)
        val btnDados = findViewById<Button>(R.id.btnDados)
        val btnChistes = findViewById<Button>(R.id.btnChistes)
        val btnVolverConfig = findViewById<Button>(R.id.btnVolverConfig)

        val telefono = intent.getStringExtra("TELEFONO") ?: "112"
        val segundosDados = intent.getIntExtra("SEGUNDOS_DADOS", 1)
        val fecha = intent.getStringExtra("FECHA") ?: ""
        val vozRapida = intent.getBooleanExtra("VOZ_RAPIDA", false)
        val dadosDobles = intent.getBooleanExtra("DADOS_DOBLES", false)

        if (fecha.isNotEmpty()) {
            tvFecha.text = "Fecha: $fecha"
        }

        Thread {
            Thread.sleep(1500)
            runOnUiThread {
                pbCarga.visibility = View.GONE
                contenedor.visibility = View.VISIBLE
            }
        }.start()

        btnLlamada.setOnClickListener {
            val intentLlamada = Intent(this, LlamadaActivity::class.java)
            intentLlamada.putExtra("TELEFONO", telefono)
            startActivity(intentLlamada)
        }

        btnURL.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com")))
        }

        btnTiempo.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.eltiempo.es")))
        }

        btnAlarma.setOnClickListener {
            val calendario = Calendar.getInstance()
            calendario.add(Calendar.MINUTE, 2)
            val horaCalculada = calendario.get(Calendar.HOUR_OF_DAY)
            val minutoCalculado = calendario.get(Calendar.MINUTE)

            val intentAlarma = Intent(AlarmClock.ACTION_SET_ALARM).apply {
                putExtra(AlarmClock.EXTRA_HOUR, horaCalculada)
                putExtra(AlarmClock.EXTRA_MINUTES, minutoCalculado)
                putExtra(AlarmClock.EXTRA_MESSAGE, "Alarma en 2 minutos")
                putExtra(AlarmClock.EXTRA_SKIP_UI, false)
            }
            startActivity(intentAlarma)
        }

        btnDados.setOnClickListener {
            val intentDados = Intent(this, DadosActivity::class.java)
            intentDados.putExtra("SEGUNDOS_DADOS", segundosDados)
            intentDados.putExtra("DADOS_DOBLES", dadosDobles)
            startActivity(intentDados)
        }

        btnChistes.setOnClickListener {
            val intentChistes = Intent(this, ChistesActivity::class.java)
            intentChistes.putExtra("VOZ_RAPIDA", vozRapida)
            startActivity(intentChistes)
        }

        btnVolverConfig.setOnClickListener {
            finish()
        }
    }
}