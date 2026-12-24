package com.rober.jarvis

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), 1)
        }
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(60, 80, 60, 60)
        }
        val titulo = TextView(this).apply {
            text = "Jarvis\n\n1. Activa la accesibilidad\n2. Inicia la escucha\n3. Di: Jarvis cambia, Jarvis pausa, Jarvis regresa"
            textSize = 20f
        }
        val btnAccesibilidad = Button(this).apply {
            text = "1. Activar accesibilidad"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        val btnEscuchar = Button(this).apply {
            text = "2. Iniciar escucha"
            setOnClickListener { startService(Intent(this@MainActivity, VoiceService::class.java)) }
        }
        layout.addView(titulo)
        layout.addView(btnAccesibilidad)
        layout.addView(btnEscuchar)
        setContentView(layout)
    }}
