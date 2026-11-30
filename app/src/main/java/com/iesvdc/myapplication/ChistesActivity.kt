package com.iesvdc.myapplication

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale
import kotlin.random.Random

class ChistesActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private var ttsListo = false
    private var ultimo = -1

    private val chistes = listOf(
        "Un hombre se encuentra con un amigo por la calle y le dice:\n Manolo ¿qué te pasa que estás blanco?.\n Nada Pepe, que vengo del médico y me ha dicho que deje de beber, fumar, hacer el amor…\n .Y ¿qué vas a hacer?.\n Pues qué quieres que haga Pepe, cambiar de médico.",
        "Mi marido es un ángel.\n   –¡Qué afortunada eres! El mío todavía está vivo.",
        "Jefe, que este mes me han pagado de menos.\n – Ya, pero el mes pasado le pagamos de más.\n – Sí, un error se entiende, pero dos…",
        "Disculpe, ¿cómo llego al hospital rápidamente?.\n Simplemente quédese un rato quieto en medio de la carretera",
        "En la consulta del médico: \nPues vamos a tener que mandar hacer una placa.\n ¿De tórax, Doctor?\n. \"No, de mármol\n.",
        "Una caja de condones, por favor\n. Son diez euros, ¿le pongo bolsa?.\n No hace falta, esta vez no es tan fea.\n",
        "Mamá, mamá ¿Por qué yo soy blanca, tu negra y papa chino?.\n -Hija de gracias que con la borrachera de ese día no ladras",
        "Estás detenido ¿Cuál es tu nombre?.\n Jaja y me río.\n -Ya te vas a ir a la carcel por gracioso, dime tu nombre porfavor.\n -Jaja y me río.\n -¿Me estas vacilando o que? Ya vas pero directo.\n -¡Ja Jaime Río cabrón que soy tartamudo!",
        "Papá un 7,2 en el examen.\n  Bien bien hijo, ¿De qué era el examen campeón?.\n -De alcoholemia papa, ve al depósito a por tu coche",
        "¿Cuantos años tienes?.\n 50.\n -Pero si llevas dos años diciéndome lo mismo.\n -Para que veas que no soy de esas que dicen un dia una cosa y otro otra"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chistes)

        val tvChiste = findViewById<TextView>(R.id.tvTextoChiste)
        val btnEscuchar = findViewById<Button>(R.id.btnEscucharChiste)
        val btnVolver = findViewById<Button>(R.id.btnVolverDesdeChistes)

        val vozRapida = intent.getBooleanExtra("VOZ_RAPIDA", false)
        tts = TextToSpeech(this, this)

        btnEscuchar.setOnClickListener {
            var idx: Int
            do {
                idx = Random.nextInt(chistes.size)
            } while (idx == ultimo && chistes.size > 1)
            ultimo = idx

            val texto = chistes[idx]
            tvChiste.text = texto

            if (ttsListo) {
                tts.setSpeechRate(if (vozRapida) 1.5f else 1.0f)
                tts.speak(texto, TextToSpeech.QUEUE_FLUSH, null, "CHISTE")
            }
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            var res = tts.setLanguage(Locale("es", "ES"))
            if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                res = tts.setLanguage(Locale.getDefault())
            }
            ttsListo = res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
}