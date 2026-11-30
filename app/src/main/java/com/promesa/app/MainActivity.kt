package com.promesa.app

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("promesa_prefs", Context.MODE_PRIVATE)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(64, 96, 64, 64)
        }

        val titulo = TextView(this).apply {
            text = "Tu promesa"
            textSize = 24f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 32)
        }

        val campo = EditText(this).apply {
            hint = "Escribe la promesa que te haces a ti mismo..."
            setText(prefs.getString("promesa", ""))
            minLines = 3
            gravity = Gravity.TOP
        }

        val guardar = Button(this).apply {
            text = "Guardar promesa"
            setOnClickListener {
                prefs.edit().putString("promesa", campo.text.toString().trim()).apply()
                Toast.makeText(this@MainActivity, "Promesa guardada", Toast.LENGTH_SHORT).show()
            }
        }

        val aviso = TextView(this).apply {
            text = "Para que Promesa funcione, activa su servicio en Accesibilidad."
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 64, 0, 16)
        }

        val accesibilidad = Button(this).apply {
            text = "Abrir Accesibilidad"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        layout.addView(titulo)
        layout.addView(campo)
        layout.addView(guardar)
        layout.addView(aviso)
        layout.addView(accesibilidad)

        val scroll = ScrollView(this)
        scroll.addView(layout)
        setContentView(scroll)
    }
}
