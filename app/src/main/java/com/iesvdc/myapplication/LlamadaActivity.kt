package com.iesvdc.myapplication

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class LlamadaActivity : AppCompatActivity() {

    private var telefonoGuardado = "112"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_llamada)

        val tvTitulo = findViewById<TextView>(R.id.tvTituloLlamada)
        val btnLlamar = findViewById<ImageButton>(R.id.btnLlamar)
        val btnVolver = findViewById<Button>(R.id.btnVolverMain)

        telefonoGuardado = intent.getStringExtra("TELEFONO") ?: "112"
        tvTitulo.text = "Llamar al $telefonoGuardado"

        btnLlamar.setOnClickListener {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CALL_PHONE), 100)
            } else {
                startActivity(Intent(Intent.ACTION_CALL, Uri.parse("tel:$telefonoGuardado")))
            }
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100 && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            startActivity(Intent(Intent.ACTION_CALL, Uri.parse("tel:$telefonoGuardado")))
        } else {
            Toast.makeText(this, "Permiso denegado", Toast.LENGTH_SHORT).show()
        }
    }
}