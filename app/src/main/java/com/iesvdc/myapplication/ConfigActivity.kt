package com.iesvdc.myapplication

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class ConfigActivity : AppCompatActivity() {

    private var fechaSeleccionada = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_config)

        val etTelefono = findViewById<EditText>(R.id.etTelefonoEmergencias)
        val spTiempo = findViewById<Spinner>(R.id.spTiempoDados)
        val btnFecha = findViewById<Button>(R.id.btnSeleccionarFecha)
        val tvFecha = findViewById<TextView>(R.id.tvFechaSeleccionada)
        val rgVelocidad = findViewById<RadioGroup>(R.id.rgVelocidadVoz)
        val cbDadosDobles = findViewById<CheckBox>(R.id.cbDadosDobles)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarTelefono)

        val tiempos = arrayOf("1 seg", "2 seg", "3 seg")
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, tiempos)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spTiempo.adapter = adaptador

        btnFecha.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(this, { _, anio, mes, dia ->
                fechaSeleccionada = String.format("%02d/%02d/%04d", dia, mes + 1, anio)
                tvFecha.text = fechaSeleccionada
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        btnGuardar.setOnClickListener {
            val telefono = etTelefono.text.toString().trim()
            if (telefono.isEmpty()) {
                Toast.makeText(this, "Introduce un teléfono", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val segundos = spTiempo.selectedItemPosition + 1
            val rbSeleccionado = findViewById<RadioButton>(rgVelocidad.checkedRadioButtonId)
            val vozRapida = rbSeleccionado.id == R.id.rbVozRapida
            val dadosDobles = cbDadosDobles.isChecked

            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("TELEFONO", telefono)
            intent.putExtra("SEGUNDOS_DADOS", segundos)
            intent.putExtra("FECHA", fechaSeleccionada)
            intent.putExtra("VOZ_RAPIDA", vozRapida)
            intent.putExtra("DADOS_DOBLES", dadosDobles)
            startActivity(intent)
        }
    }
}